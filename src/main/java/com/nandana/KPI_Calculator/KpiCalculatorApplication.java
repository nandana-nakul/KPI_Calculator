package com.nandana.KPI_Calculator;

import com.nandana.KPI_Calculator.Config.KpiProperties;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class KpiCalculatorApplication {

	public static void main(String[] args) {
		SpringApplication.run(KpiCalculatorApplication.class, args);
	}
//	@Bean
//    CommandLineRunner printKpi(KpiProperties kpi) {
//		return args -> System.out.println("KPI settings: " + kpi);
//	}


}
