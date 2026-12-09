package com.nandana.KPI_Calculator.Controller;

import com.nandana.KPI_Calculator.DTO.DashboardResponse;
import com.nandana.KPI_Calculator.Service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;

@RestController
@RequestMapping("/api")
public class DashboardController {

    private final DashboardService dashboardService;


    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/employees/{id}/dashboard")
    public DashboardResponse getDashBoard(@PathVariable Integer id, @RequestParam(defaultValue = "6" )int months,
                                          @RequestParam(required = false)YearMonth endMonth)
    {
        return dashboardService.getDashboard(id,months,endMonth);
    }

}
