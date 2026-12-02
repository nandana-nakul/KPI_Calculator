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
    @Column(nullable = false)
    Integer year;
    @Column(nullable = false)
    Integer month;
    @Column(nullable = false)
    Integer prsMerged;
    @Column(nullable = false)
    Integer reviewsCompleted;
    @Column(nullable = false)
    Integer commits ;
    @Column(nullable = false)
    Double avgPrMergeHours;
    @Column(nullable = false)
    LocalDateTime syncedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id" , nullable = false)
    private Employee employee;



}
