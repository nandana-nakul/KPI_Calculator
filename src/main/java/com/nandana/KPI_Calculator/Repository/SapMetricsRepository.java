package com.nandana.KPI_Calculator.Repository;

import com.nandana.KPI_Calculator.Entity.GithubMetrics;
import com.nandana.KPI_Calculator.Entity.SapMetrics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SapMetricsRepository extends JpaRepository<SapMetrics,Integer> {

    Optional<SapMetrics> findByEmployeeIdAndYearAndMonth(Integer employeeId, Integer year, Integer month);

    List<SapMetrics> findByEmployeeId(Integer employeeId);

}
