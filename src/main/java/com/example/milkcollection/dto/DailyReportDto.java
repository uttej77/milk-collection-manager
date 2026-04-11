package com.example.milkcollection.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DailyReportDto {
    private LocalDate date;
    private BigDecimal totalMilkQuantity;
    private BigDecimal totalEarnings;
    private Long totalFarmers;
    
    private BigDecimal morningMilkQuantity;
    private BigDecimal morningEarnings;
    
    private BigDecimal eveningMilkQuantity;
    private BigDecimal eveningEarnings;
}
