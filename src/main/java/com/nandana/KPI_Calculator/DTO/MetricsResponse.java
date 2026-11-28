package com.nandana.KPI_Calculator.DTO;

import lombok.Data;

@Data
public class MetricsResponse {

    Integer employeeId;
    String month;
    GithubResponse github;
    SapResponse sap;
    JiraResponse jira;

}
