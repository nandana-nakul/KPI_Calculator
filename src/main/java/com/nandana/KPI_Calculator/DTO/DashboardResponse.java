package com.nandana.KPI_Calculator.DTO;

import lombok.Data;

import java.util.List;

@Data
public class DashboardResponse {

    private EmployeeInfo employee;
    private Current current;
    private List<MonthPoint> history;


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
