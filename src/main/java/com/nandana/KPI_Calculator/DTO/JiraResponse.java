package com.nandana.KPI_Calculator.DTO;

import lombok.Data;

@Data
public class JiraResponse {
    Integer story_points_committed ;
    Integer story_points_completed ;
    Integer issues_resolved ;
    Integer bugs_resolved ;
    Integer bugs_reopened ;
}
