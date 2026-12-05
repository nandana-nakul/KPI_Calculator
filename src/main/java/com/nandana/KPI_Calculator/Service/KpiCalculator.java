package com.nandana.KPI_Calculator.Service;

import com.nandana.KPI_Calculator.Config.KpiProperties;
import com.nandana.KPI_Calculator.DTO.KpiScores;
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

   public Double overall(Double delivery,Double codeOutput, Double collaboration , Double quality ,Double attendance )
   {
       KpiProperties.Weight weight = kpi.getWeight();
       double total = 0;
       double weights  = 0;

       if(delivery!= null)
       {
           total = total +delivery * weight.getDelivery();
           weights = weights + weight.getDelivery();
       }

       if(codeOutput != null)
       {
           total = total + codeOutput * weight.getCodeOutput();
           weights = weights + weight.getCodeOutput();
       }

       if(collaboration != null)
       {
           total = total + collaboration * weight.getCollaboration();
           weights = weights + weight.getCollaboration();
       }

       if(quality !=null)
       {
           total = total + quality * weight.getQuality();
           weights = weights + weight.getQuality();
       }

       if(attendance != null)
       {
           total = total + attendance * weight.getAttendance();
           weights = weights + weight.getAttendance();
       }

       if(weights == 0)
       {
           return null;
       }

       return total / weights ;

   }

    public KpiScores calculate(GithubMetrics git , JiraMetrics jira , SapMetrics sap)
    {
        Double delivery = delivery(jira);
        Double codeOutput = codeOutput(git);
        Double collaboration = collaboration(git);
        Double quality = quality(jira);
        Double attendance = attendance(sap);
        Double overall = overall(delivery , codeOutput ,collaboration , quality , attendance);


        KpiScores scores = new KpiScores();

        scores.setDelivery(round(delivery));
        scores.setCodeOutput(round(codeOutput));
        scores.setCollaboration(round(collaboration));
        scores.setQuality(round(quality));
        scores.setAttendance(round(attendance));
        scores.setOverall(round(overall));
        return scores;

    }

    private Double round(Double value)
    {
        if( value== null)
        {
            return null;
        }
        return Math.round(value * 10)/10.0;
    }



}
