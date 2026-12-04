package com.nandana.KPI_Calculator.Config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix="kpi")
public class KpiProperties {

    private Target target =new Target();
    private Weight weight =new Weight();

    @Data
    public static class Target {
        int prsMerged;
        int reviewsCompleted;
    }

    @Data
    public static class Weight {
        double delivery;
        double codeOutput;
        double collaboration;
        double quality;
        double attendance;
    }
}
