package com.example.milkcollection.model;

import com.example.milkcollection.model.enums.RateType;
import com.example.milkcollection.model.enums.Session;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "milk_collections")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MilkCollection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "farmer_id", nullable = false)
    private Farmer farmer;

    @Column(name = "date_time", nullable = false)
    private LocalDateTime dateTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Session session;

    @Column(name = "milk_quantity", nullable = false, precision = 10, scale = 2)
    private BigDecimal milkQuantity;

    @Column(name = "fat_percentage", nullable = false, precision = 5, scale = 2)
    private BigDecimal fatPercentage;

    @Column(name = "rate_per_fat", nullable = true, precision = 10, scale = 2)
    private BigDecimal ratePerFat;

    @Enumerated(EnumType.STRING)
    @Column(name = "applied_rate_type")
    private RateType appliedRateType;

    @Column(name = "rate_per_liter", nullable = true, precision = 10, scale = 2)
    private BigDecimal ratePerLiter;

    @Column(name = "total_amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;
}
