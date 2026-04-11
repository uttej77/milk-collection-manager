package com.example.milkcollection.dto;

import com.example.milkcollection.model.enums.Session;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MilkCollectionDto {
    private Long id;
    
    @NotNull(message = "Farmer ID is required")
    private Long farmerId;
    
    private String farmerName; // For display purposes
    
    @NotNull(message = "Session is required")
    private Session session;
    
    @NotNull(message = "Milk Quantity is required")
    private BigDecimal milkQuantity;
    
    @NotNull(message = "Fat Percentage is required")
    private BigDecimal fatPercentage;
    
    // These might be auto-calculated/set by backend, so they aren't strictly required on creation requests
    private BigDecimal ratePerFat;
    private BigDecimal ratePerLiter;
    private String appliedRateType;
    private BigDecimal totalAmount;
    private LocalDateTime dateTime;
}
