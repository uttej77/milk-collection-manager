package com.example.milkcollection.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "rate_configs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RateConfig {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rate_per_fat", nullable = false, precision = 10, scale = 2)
    private BigDecimal ratePerFat;

    @Column(name = "effective_date", nullable = false)
    private LocalDateTime effectiveDate;
    
    @Column(name = "is_active", nullable = false)
    private Boolean isActive;
}
