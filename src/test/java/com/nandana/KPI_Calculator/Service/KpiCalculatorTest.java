package com.nandana.KPI_Calculator.Service;

import com.nandana.KPI_Calculator.Config.KpiProperties;
import com.nandana.KPI_Calculator.Entity.GithubMetrics;
import com.nandana.KPI_Calculator.Entity.JiraMetrics;
import com.nandana.KPI_Calculator.Entity.SapMetrics;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class KpiCalculatorTest {
    private KpiCalculator calculator;

    @BeforeEach
    void setUp() {
        KpiProperties props = new KpiProperties();
        props.getTarget().setPrsMerged(10);
        props.getTarget().setReviewsCompleted(15);
        props.getWeight().setDelivery(0.30);
        props.getWeight().setCodeOutput(0.20);
        props.getWeight().setCollaboration(0.15);
        props.getWeight().setQuality(0.20);
        props.getWeight().setAttendance(0.15);
        calculator = new KpiCalculator(props);
    }

    @Test
    void delivery_normalCase() {
        assertEquals(84.0, calculator.delivery(jira(50, 42, 0, 0)), 0.001);
    }

    @Test
    void delivery_moreThanCommitted_isCutTo100() {
        assertEquals(100.0, calculator.delivery(jira(10, 15, 0, 0)), 0.001);
    }

    @Test
    void delivery_noJiraRow_isNull() {
        assertNull(calculator.delivery(null));
    }

    @Test
    void delivery_zeroCommitted_isNull() {
        assertNull(calculator.delivery(jira(0, 5, 0, 0)));
    }

    private JiraMetrics jira(int committed, int completed, int bugsResolved, int bugsReopened) {
        JiraMetrics j = new JiraMetrics();
        j.setStoryPointsCommitted(committed);
        j.setStoryPointsCompleted(completed);
        j.setBugsResolved(bugsResolved);
        j.setBugsReopened(bugsReopened);
        return j;
    }
    @Test
    void collaboration_14of15() {
        assertEquals(93.33, calculator.collaboration(github(8, 14)), 0.01);
    }
    @Test
    void quality_moreReopenedThanResolved_isCutTo0() {
        assertEquals(0.0, calculator.quality(jira(50, 46, 2, 5)), 0.001);
    }
    @Test
    void attendance_monthAllLeave_isNull() {
        assertNull(calculator.attendance(sap(20, 0, 20)));
    }

    private GithubMetrics github(int prsMerged, int reviews) {
        GithubMetrics g = new GithubMetrics();
        g.setPrsMerged(prsMerged);
        g.setReviewsCompleted(reviews);
        return g;
    }

    private SapMetrics sap(int workingDays, int daysPresent, int leaveDays) {
        SapMetrics s = new SapMetrics();
        s.setWorkingDays(workingDays);
        s.setDaysPresent(daysPresent);
        s.setApprovedLeaveDays(leaveDays);
        return s;

    }
}
