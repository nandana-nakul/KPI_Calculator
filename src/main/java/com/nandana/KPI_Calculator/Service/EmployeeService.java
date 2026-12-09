package com.nandana.KPI_Calculator.Service;

import com.nandana.KPI_Calculator.DTO.*;
import com.nandana.KPI_Calculator.Entity.Employee;
import com.nandana.KPI_Calculator.Entity.GithubMetrics;
import com.nandana.KPI_Calculator.Entity.JiraMetrics;
import com.nandana.KPI_Calculator.Entity.SapMetrics;
import com.nandana.KPI_Calculator.Mapper.EmployeeMapper;
import com.nandana.KPI_Calculator.Mapper.GitHubMapper;
import com.nandana.KPI_Calculator.Mapper.JiraMapper;
import com.nandana.KPI_Calculator.Mapper.SapMapper;
import com.nandana.KPI_Calculator.Repository.EmployeeRepository;
import com.nandana.KPI_Calculator.Repository.GitHubMetricsRepository;
import com.nandana.KPI_Calculator.Repository.JiraMetricsRepository;
import com.nandana.KPI_Calculator.Repository.SapMetricsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    GitHubMetricsRepository gitHubMetricsRepository;

    @Autowired
    JiraMetricsRepository jiraMetricsRepository;

    @Autowired
    SapMetricsRepository sapMetricsRepository;

    @Autowired
    EmployeeMapper employeeMapper;

    @Autowired
    GitHubMapper gitHubMapper;

    @Autowired
    JiraMapper jiraMapper;

    @Autowired
    SapMapper sapMapper;

    @Autowired
    DashboardService dashboardService;

    @Autowired
    private MessageSource messageSource;


    public List<EmployeeResponse> getEmployees(String team) {

        List<Employee> employees = new ArrayList<>();

        if(team==null || team.isEmpty())
        {
            employees = employeeRepository.findAll();
        }
        else
        {
            employees = employeeRepository.findAllByTeam(team);
        }

        List<EmployeeResponse> responses = new ArrayList<>();
        for (Employee employee : employees)
        {
            EmployeeResponse er = employeeMapper.toResponse(employee);
            addLatestScore(er);
            responses.add(er);

        }
        return responses;

    }

    public EmployeeResponse getOne(Integer id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        if(employee.isEmpty())
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        Employee emp = employee.get();
        EmployeeResponse response =employeeMapper.toResponse(emp);
        addLatestScore(response);
        return response;

    }

    public MetricsResponse getRawMetrics(Integer year, Integer month, Integer id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        if(employee.isEmpty())
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        Optional<GithubMetrics> githubMetrics = gitHubMetricsRepository.findByEmployeeIdAndYearAndMonth(id,year,month);
        GithubMetrics git = null;
        if(githubMetrics.isPresent())
        {
           git = githubMetrics.get();
        }

        Optional<JiraMetrics> jiraMetrics = jiraMetricsRepository.findByEmployeeIdAndYearAndMonth(id,year,month);
        JiraMetrics jira = null;
        if(jiraMetrics.isPresent())
        {
            jira =  jiraMetrics.get();
        }

        Optional<SapMetrics> sapMetrics = sapMetricsRepository.findByEmployeeIdAndYearAndMonth(id,year,month);
        SapMetrics sap = null;
        if(sapMetrics.isPresent())
        {
            sap = sapMetrics.get();
        }

        MetricsResponse response = new MetricsResponse();
        response.setEmployeeId(id);
        response.setMonth(String.format("%d-%02d", year, month));

        GithubResponse githubResponse = git != null ? gitHubMapper.gitResponse(git) : null;
        response.setGithub(githubResponse);

        SapResponse sapResponse = sap !=null ? sapMapper.sapResponse(sap) : null;
        response.setSap(sapResponse);

        JiraResponse jiraResponse = jira != null ? jiraMapper.jiraResponse(jira) : null;
        response.setJira(jiraResponse);

        return response;
    }

    private void addLatestScore(EmployeeResponse response)
    {
        YearMonth latest = dashboardService.lastCompleteMonth();
        KpiScores scores = dashboardService.scoresForMonth(response.getId(), latest);
        response.setLatestMonth(latest.toString());
        response.setLatestOverallScore(scores.getOverall());
    }
}
