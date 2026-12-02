package com.nandana.KPI_Calculator.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name ="sap_metric",uniqueConstraints = @UniqueConstraint(
        name = "uk_sap_metrics_employee_year_month",
        columnNames = {"employee_id", "year", "month"}))
@Data
public class SapMetrics {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id ;
    @Column(nullable = false)
    Integer year;
    @Column(nullable = false)
    Integer month;
    @Column(nullable = false)
    Integer workingDays;
    @Column(nullable = false)
    Integer daysPresent;
    @Column(nullable = false)
    Integer approvedLeaveDays;
    @Column(nullable = false)
    Integer lateCheckIns;
    @Column(nullable = false)
    LocalDateTime syncedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id" , nullable = false)
    private Employee employee;

}
