package com.example.milkcollection.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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
public class CustomerSaleDto {
    private Long id;

    @NotNull(message = "Customer ID is required")
    private Long customerId;
    private String customerName;

    private LocalDateTime dateTime;

    private BigDecimal otherAmount;

    private BigDecimal milkQuantity;

    private BigDecimal amount; // typically calculated in backend

    private String description;
}
