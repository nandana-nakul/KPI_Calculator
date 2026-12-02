package com.nandana.KPI_Calculator.DTO;

import lombok.Data;

@Data
public class JiraResponse {
    Integer storyPointsCommitted;
    Integer storyPointsCompleted;
    Integer issuesResolved;
    Integer bugsResolved;
    Integer bugsReopened;
}
