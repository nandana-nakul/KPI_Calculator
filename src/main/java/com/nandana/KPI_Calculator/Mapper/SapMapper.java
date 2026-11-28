package com.nandana.KPI_Calculator.Mapper;

import com.nandana.KPI_Calculator.DTO.SapResponse;
import com.nandana.KPI_Calculator.Entity.SapMetrics;
import org.springframework.stereotype.Component;

@Component
public class SapMapper {
    public SapResponse sapResponse(SapMetrics sapMetrics)
    {
        SapResponse sp = new SapResponse();
        sp.setDaysPresent(sapMetrics.getDays_present());
        sp.setApprovedLeaveDays(sapMetrics.getApproved_leave_days());
        sp.setLateCheckIns(sapMetrics.getLate_check_ins());
        sp.setWorkingDays(sapMetrics.getWorking_days());
        return sp;
    }


}
