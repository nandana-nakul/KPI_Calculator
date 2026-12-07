package com.nandana.KPI_Calculator.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

@Service
public class DashboardService {

    public YearMonth completeMonth()
    {
        return YearMonth.from(LocalDate.now()).minusMonths(1);
    }

    private List<YearMonth> lastMonths(YearMonth endMonth, int count)
    {
        List<YearMonth> months= new ArrayList<>();
        for(int i = count-1 ; i>=0 ; i--)
        {
            months.add(endMonth.minusMonths(i));
        }
        return months;
    }

}
