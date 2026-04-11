package com.example.milkcollection.dto;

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
public class DebtDto {
    private Long id;
    
    @NotNull(message = "Farmer ID is required")
    private Long farmerId;
    
    private String farmerName; // For display purposes
    
    @NotNull(message = "Amount is required")
    private BigDecimal amount;
    
    private String description;
    private LocalDateTime dateTime;
}
