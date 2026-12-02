package com.nandana.KPI_Calculator.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name ="employee")
@Data
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    @Column(nullable = false)
    String name ;
    @Column(nullable = false)
    String email;
    @Column(nullable = false)
    String team;
    @Column(nullable = false)
    String role ;
    @Column(nullable = false)
    String githubUsername;
    @Column(nullable = false)
    String jiraAccountId;
    @Column(nullable = false)
    String sapPersonnelNumber;
    @Column(nullable = false)
    LocalDateTime createdAt;

    @PrePersist
    void onCreate()
    {
        createdAt = LocalDateTime.now();
    }

}
