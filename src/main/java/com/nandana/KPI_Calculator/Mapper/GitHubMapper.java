package com.nandana.KPI_Calculator.Mapper;

import com.nandana.KPI_Calculator.DTO.GithubResponse;
import com.nandana.KPI_Calculator.Entity.GithubMetrics;
import org.springframework.stereotype.Component;

@Component
public class GitHubMapper {
    public GithubResponse gitResponse(GithubMetrics githubMetrics) {
        GithubResponse gr = new GithubResponse();
        gr.setPrsMerged(githubMetrics.getPrsMerged());
        gr.setReviewsCompleted(githubMetrics.getReviewsCompleted());
        gr.setCommits(githubMetrics.getCommits());
        gr.setAvgPrMergeHours(githubMetrics.getAvgPrMergeHours());
        return gr;

    }
}

