package com.nandana.KPI_Calculator.DTO;

import lombok.Data;

@Data
public class GithubResponse {
    Integer prsMerged;
    Integer reviewsCompleted;
    Integer commits;
    Double avgPrMergeHours;
}
