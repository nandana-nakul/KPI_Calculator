package com.nandana.KPI_Calculator.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = " jira_metrics",uniqueConstraints = @UniqueConstraint(
        name = "uk_jira_metrics_employee_year_month",
        columnNames = {"employee_id", "year", "month"}))
@Data
public class JiraMetrics {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    Integer id;

    @Column(nullable = false)
    Integer year;

    @Column(nullable = false)
    Integer month;

    @Column(nullable = false)
    Integer storyPointsCommitted;

    @Column(nullable = false)
    Integer storyPointsCompleted;

    @Column(nullable = false)
    Integer issuesResolved;

    @Column(nullable = false)
    Integer bugsResolved;

    @Column(nullable = false)
    Integer bugsReopened;

    @Column(nullable = false)
    LocalDateTime syncedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id" , nullable = false)
    private Employee employee;

}
