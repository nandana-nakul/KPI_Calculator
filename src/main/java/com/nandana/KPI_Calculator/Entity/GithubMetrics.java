package com.nandana.KPI_Calculator.Entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "github_metrics",uniqueConstraints = @UniqueConstraint(
        name = "uk_github_metrics_employee_year_month",
        columnNames = {"employee_id", "year", "month"}))
@Data

public class GithubMetrics {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id ;
    String year;
    String month;
    Integer prs_merged ;
    Integer reviews_completed ;
    Integer commits ;
    Double avg_pr_merge_hours ;
    LocalDateTime synced_at;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id" , nullable = false)
    private Employee employee;



}
