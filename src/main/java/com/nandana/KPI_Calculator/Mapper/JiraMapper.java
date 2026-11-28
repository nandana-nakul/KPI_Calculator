package com.nandana.KPI_Calculator.Mapper;

import com.nandana.KPI_Calculator.DTO.GithubResponse;
import com.nandana.KPI_Calculator.DTO.JiraResponse;
import com.nandana.KPI_Calculator.Entity.GithubMetrics;
import com.nandana.KPI_Calculator.Entity.JiraMetrics;
import org.springframework.stereotype.Component;

@Component
public class JiraMapper {
    public JiraResponse jiraResponse(JiraMetrics jiraMetrics) {
        JiraResponse jr = new JiraResponse();
        jr.setBugs_reopened(jiraMetrics.getBugs_reopened());
        jr.setBugs_resolved(jiraMetrics.getBugs_resolved());
        jr.setIssues_resolved(jiraMetrics.getIssues_resolved());
        jr.setStory_points_committed(jiraMetrics.getStory_points_committed());
        jr.setStory_points_completed(jiraMetrics.getStory_points_completed());
        return jr;
    }
}