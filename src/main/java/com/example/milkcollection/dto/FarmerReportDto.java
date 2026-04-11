package com.example.milkcollection.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FarmerReportDto {
    private Long farmerId;
    private String farmerName;
    private BigDecimal totalMilkQuantity;
    private BigDecimal totalEarnings;
    private BigDecimal totalDebt;
}
