package com.nandana.KPI_Calculator.Repository;

import com.nandana.KPI_Calculator.Entity.GithubMetrics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GitHubMetricsRepository extends JpaRepository<GithubMetrics,Integer> {

    Optional<GithubMetrics> findByEmployeeIdAndYearAndMonth(Integer employeeId, Integer year, Integer month);

    List<GithubMetrics> findByEmployeeId(Integer employeeId);
}
