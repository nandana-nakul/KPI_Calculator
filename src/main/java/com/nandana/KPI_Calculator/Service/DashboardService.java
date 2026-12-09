package com.nandana.KPI_Calculator.Service;

import com.nandana.KPI_Calculator.Config.KpiProperties;
import com.nandana.KPI_Calculator.DTO.DashboardResponse;
import com.nandana.KPI_Calculator.DTO.KpiScores;
import com.nandana.KPI_Calculator.DTO.MonthPoint;
import com.nandana.KPI_Calculator.Entity.Employee;
import com.nandana.KPI_Calculator.Entity.GithubMetrics;
import com.nandana.KPI_Calculator.Entity.JiraMetrics;
import com.nandana.KPI_Calculator.Entity.SapMetrics;
import com.nandana.KPI_Calculator.Repository.EmployeeRepository;
import com.nandana.KPI_Calculator.Repository.GitHubMetricsRepository;
import com.nandana.KPI_Calculator.Repository.JiraMetricsRepository;
import com.nandana.KPI_Calculator.Repository.SapMetricsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;

@Service
public class DashboardService {

    @Autowired
    GitHubMetricsRepository githubMetricsRepository;

    @Autowired
    JiraMetricsRepository jiraMetricsRepository;

    @Autowired
    SapMetricsRepository sapMetricsRepository;

    public YearMonth lastCompleteMonth()
    {
        return YearMonth.from(LocalDate.now()).minusMonths(1);
    }

    private List<YearMonth> lastMonths(YearMonth endMonth, int count)
    {
        List<YearMonth> months= new ArrayList<>();
        for(int i = count-1 ; i>=0 ; i--)
        {
            months.add(endMonth.minusMonths(i));
        }
        return months;
    }


    private final EmployeeRepository empRepository;
    private final GitHubMetricsRepository gitRepository;
    private final JiraMetricsRepository jiraRepository;
    private final SapMetricsRepository sapRepository;
    private final KpiCalculator kpiCalculator;


    public DashboardService(EmployeeRepository empRepository, GitHubMetricsRepository gitRepository,
                            JiraMetricsRepository jiraRepository, SapMetricsRepository sapRepository, KpiProperties kpiProperties) {
        this.empRepository = empRepository;
        this.gitRepository = gitRepository;
        this.jiraRepository = jiraRepository;
        this.sapRepository = sapRepository;
        this.kpiCalculator = new KpiCalculator(kpiProperties);
    }

    public DashboardResponse getDashboard(Integer id, int months, YearMonth endMonth)
    {
        Optional<Employee> employee = empRepository.findById(id);
        if(employee.isEmpty())
        {
            throw  new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        Employee emp = employee.get();

    List<YearMonth> monthList = lastMonths(endMonth , months);

        Map<YearMonth , SapMetrics> sapMetricsMap = new HashMap<>();
        for(SapMetrics row : sapRepository.findByEmployeeId(id))
        {
            YearMonth month = YearMonth.of(row.getYear(),row.getMonth());
            if(monthList.contains(month))
            {
                sapMetricsMap.put(month,row);
            }
        }

        Map<YearMonth , JiraMetrics> jiraMetricsMap = new HashMap<>();
        for(JiraMetrics row : jiraRepository.findByEmployeeId(id))
        {
            YearMonth month = YearMonth.of(row.getYear(), row.getMonth());
            if(monthList.contains(month))
            {
                jiraMetricsMap.put(month,row);
            }
        }

        Map<YearMonth , GithubMetrics> githubMetricsMap = new HashMap<>();
        for(GithubMetrics row : gitRepository.findByEmployeeId(id))
        {
            YearMonth month = YearMonth.of(row.getYear(),row.getMonth());
            if(monthList.contains(month))
            {
                githubMetricsMap.put(month,row);
            }
        }

    List<MonthPoint> history = new ArrayList<>();
        for(YearMonth month : monthList)
        {
            history.add(toMonthPoint(month,sapMetricsMap.get(month),jiraMetricsMap.get(month),githubMetricsMap.get(month)));
        }

        DashboardResponse response = new DashboardResponse();
        response.setEmployee(toEmployeeInfo(emp));
        response.setHistory(history);
        response.setCurrent(toCurrent(history));
        return response;



    }

    private MonthPoint toMonthPoint(YearMonth month, SapMetrics sap, JiraMetrics jira,
                                    GithubMetrics git)
    {
        MonthPoint point= new MonthPoint();
        point.setMonth(month.toString());
        point.setScores(kpiCalculator.calculate(git,jira,sap));

        if(git != null)
        {
            point.setPrsMerged(git.getPrsMerged());
            point.setReviewsCompleted(git.getReviewsCompleted());
        }

        if(jira != null)
        {
            point.setStoryPointCommited(jira.getStoryPointsCommitted());
            point.setReviewsCompleted(jira.getStoryPointsCompleted());
        }

        if(sap != null)
        {
            point.setDaysPresent(sap.getDaysPresent());
        }
        return point;
    }

    private DashboardResponse.Current toCurrent(List<MonthPoint> history)
    {
        MonthPoint last = history.get(history.size()-1);
        MonthPoint previous = history.get(history.size()-2);

        DashboardResponse.Highlights highlights = new DashboardResponse.Highlights();
        highlights.setPrsMerged(last.getPrsMerged());
        highlights.setReviewsCompleted(last.getReviewsCompleted());
        highlights.setStoryPointsCompleted(last.getStoryPointCompleted());

        DashboardResponse.Current current = new DashboardResponse.Current();
        current.setMonths(last.getMonth());
        current.setScores(last.getScores());
        current.setPreviousOverallScores(previous.getScores().getOverall());
        current.setHighlights(highlights);
        return current;
    }

    private DashboardResponse.EmployeeInfo toEmployeeInfo(Employee employee)
    {
        DashboardResponse.EmployeeInfo info = new DashboardResponse.EmployeeInfo();
        info.setId(employee.getId());
        info.setName(employee.getName());
        info.setRole(employee.getRole());
        info.setTeam(employee.getTeam());
        return info;
    }

    public KpiScores scoresForMonth(Integer employeeId , YearMonth month)
    {
        int year = month.getYear();
        int monthValue = month.getMonthValue();

        GithubMetrics git = githubMetricsRepository.findByEmployeeIdAndYearAndMonth(employeeId,year,monthValue).orElse(null);
        JiraMetrics jira = jiraMetricsRepository.findByEmployeeIdAndYearAndMonth(employeeId,year,monthValue).orElse(null);
        SapMetrics sap = sapMetricsRepository.findByEmployeeIdAndYearAndMonth(employeeId,year,monthValue).orElse(null);

        return kpiCalculator.calculate(git,jira,sap);

    }

    }

