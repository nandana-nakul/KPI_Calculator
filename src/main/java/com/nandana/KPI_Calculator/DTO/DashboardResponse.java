package com.nandana.KPI_Calculator.DTO;

import lombok.Data;

import javax.swing.text.Highlighter;
import java.util.List;

@Data
public class DashboardResponse {

    private EmployeeInfo employee;
    private Current curr;
    private List<MonthPoint> Months;

    @Data
    public static class EmployeeInfo{
        Integer id;
        String name;
        String role;
        String team;
    }

    @Data
    public static class Current
    {
        KpiScores scores;
        String months;
        Double previousOverallScores;
        Highlights highlights;
    }

    @Data
    public static class Highlights
    {
        Integer prsMerged;
        Integer storyPointsCompleted;
        Integer reviewsCompleted;
    }
}
