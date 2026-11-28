package com.nandana.KPI_Calculator.Mapper;

import com.nandana.KPI_Calculator.DTO.GithubResponse;
import com.nandana.KPI_Calculator.Entity.GithubMetrics;
import org.springframework.stereotype.Component;

@Component
public class GitHubMapper {
    public GithubResponse gitResponse(GithubMetrics githubMetrics) {
        GithubResponse gr = new GithubResponse();
        gr.setPrsMerged(githubMetrics.getPrs_merged());
        gr.setReviewsCompleted(githubMetrics.getReviews_completed());
        gr.setCommits(githubMetrics.getCommits());
        gr.setAvgPrMergeHours(githubMetrics.getAvg_pr_merge_hours());
        return gr;

    }
}

