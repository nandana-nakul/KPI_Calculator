package com.nandana.KPI_Calculator.DTO;

import lombok.Data;

@Data
public class SapResponse {
    Integer workingDays;
    Integer daysPresent;
    Integer approvedLeaveDays;
    Integer lateCheckIns;

}
