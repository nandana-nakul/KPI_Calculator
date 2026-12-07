package com.nandana.KPI_Calculator.Service;

import com.nandana.KPI_Calculator.Config.KpiProperties;
import com.nandana.KPI_Calculator.DTO.DashboardResponse;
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
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;

@Service
public class DashboardService {

    public YearMonth completeMonth()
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


    public DashboardService(EmployeeRepository empRepository, GitHubMetricsRepository gitRepository, JiraMetricsRepository jiraRepository,
                            SapMetricsRepository sapRepository, KpiProperties kpiProperties) {
        this.empRepository = empRepository;
        this.gitRepository = gitRepository;
        this.jiraRepository = jiraRepository;
        this.sapRepository = sapRepository;
        this.kpiCalculator = new KpiCalculator(kpiProperties);
    }

    public DashboardResponse response(Integer id, int months, YearMonth endMonth)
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


        return null;


    }





}
