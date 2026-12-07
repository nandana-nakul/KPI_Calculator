package com.nandana.KPI_Calculator.DTO;

import lombok.Data;

@Data
public class MonthPoint {
    String month;
    KpiScores scores;
    Integer storyPointCommited;
    Integer storyPointCompleted;
    Integer prsMerged;
    Integer reviewsCompleted;
    Integer daysPresent;

}
