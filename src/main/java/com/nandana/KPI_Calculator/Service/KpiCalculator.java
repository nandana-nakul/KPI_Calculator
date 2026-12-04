package com.nandana.KPI_Calculator.Service;

import com.nandana.KPI_Calculator.Config.KpiProperties;
import com.nandana.KPI_Calculator.Entity.GithubMetrics;
import com.nandana.KPI_Calculator.Entity.JiraMetrics;
import com.nandana.KPI_Calculator.Entity.SapMetrics;

public class KpiCalculator {

    private final KpiProperties kpi;

   public KpiCalculator(KpiProperties kpi)
   {
        this.kpi = kpi;
   }

   public Double delivery(JiraMetrics jiraMetrics)
   {
       if(jiraMetrics==null)
       {
           return null;
       }

       if(jiraMetrics.getStoryPointsCommitted()==0)
       {
           return null;
       }

       double score = (double) jiraMetrics.getStoryPointsCompleted() / jiraMetrics.getStoryPointsCommitted() * 100.0;
       return limit(score);

   }

   public Double codeOutput(GithubMetrics git)
   {
       if(git == null)
       {
           return null;
       }
       double score = (double) (git.getPrsMerged() * 100) / kpi.getTarget().getPrsMerged();
       return limit(score);
   }

   public Double collaboration(GithubMetrics git)
   {
       if( git == null)
       {
           return null;
       }

       double score = (double) (git.getReviewsCompleted() * 100) / kpi.getTarget().getReviewsCompleted();
       return limit(score);
   }

   public Double quality(JiraMetrics jira)
   {
       if(jira == null)
       {
           return null;
       }
       if(jira.getBugsResolved()==0)
       {
           return null;
       }
       double score = 100 - (double) (jira.getBugsReopened() * 100) / jira.getBugsResolved();
       return limit(score);

   }

   public Double attendance(SapMetrics sap)
   {
       if(sap == null)
       {
           return null;
       }
       if(sap.getWorkingDays() - sap.getApprovedLeaveDays()<=0)
       {
           return null;
       }
       double score = (double) sap.getDaysPresent() / (sap.getWorkingDays()-sap.getApprovedLeaveDays()) *100;
       return limit(score);
   }

   private double limit(double score)
   {
       if(score > 100)
       {
           return 100;
       } else if (score < 0)
       {
           return 0;
       }
       else
       {
           return score;
       }
   }



}
