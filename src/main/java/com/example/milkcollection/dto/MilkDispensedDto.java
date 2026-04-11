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
public class MilkDispensedDto {
    private Long id;
    private Long vendorId;
    private String vendorName;
    private String session;
    private BigDecimal milkQuantity;
    private BigDecimal fatPercentage;
    private String dateTime;
}
