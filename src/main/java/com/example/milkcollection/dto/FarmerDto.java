package com.example.milkcollection.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FarmerDto {
    private Long id;
    
    @NotBlank(message = "Name is mandatory")
    private String name;
    
    @NotBlank(message = "Phone number is mandatory")
    private String phoneNumber;
    
    private String village;
    
    private java.math.BigDecimal ratePerFat;
    
    private String rateType;
    
    private java.math.BigDecimal ratePerLiter;
}
