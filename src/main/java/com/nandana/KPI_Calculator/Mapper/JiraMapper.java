package com.nandana.KPI_Calculator.Mapper;

import com.nandana.KPI_Calculator.DTO.JiraResponse;
import com.nandana.KPI_Calculator.Entity.JiraMetrics;
import org.springframework.stereotype.Component;

@Component
public class JiraMapper {
    public JiraResponse jiraResponse(JiraMetrics jiraMetrics) {
        JiraResponse jr = new JiraResponse();
        jr.setBugsReopened(jiraMetrics.getBugsReopened());
        jr.setBugsResolved(jiraMetrics.getBugsResolved());
        jr.setIssuesResolved(jiraMetrics.getIssuesResolved());
        jr.setStoryPointsCommitted(jiraMetrics.getStoryPointsCommitted());
        jr.setStoryPointsCompleted(jiraMetrics.getStoryPointsCompleted());
        return jr;
    }
}