package com.nandana.KPI_Calculator.Mapper;

import com.nandana.KPI_Calculator.DTO.SapResponse;
import com.nandana.KPI_Calculator.Entity.SapMetrics;
import org.springframework.stereotype.Component;

@Component
public class SapMapper {
    public SapResponse sapResponse(SapMetrics sapMetrics)
    {
        SapResponse sp = new SapResponse();
        sp.setDaysPresent(sapMetrics.getDaysPresent());
        sp.setApprovedLeaveDays(sapMetrics.getApprovedLeaveDays());
        sp.setLateCheckIns(sapMetrics.getLateCheckIns());
        sp.setWorkingDays(sapMetrics.getWorkingDays());
        return sp;
    }


}
