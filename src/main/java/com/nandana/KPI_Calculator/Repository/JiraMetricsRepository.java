package com.nandana.KPI_Calculator.Repository;

import com.nandana.KPI_Calculator.Entity.GithubMetrics;
import com.nandana.KPI_Calculator.Entity.JiraMetrics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface JiraMetricsRepository extends JpaRepository<JiraMetrics,Integer> {

    Optional<JiraMetrics> findByEmployeeIdAndYearAndMonth(Integer employeeId, Integer year, Integer month);

    List<JiraMetrics> findByEmployeeId(Integer employeeId);
}

