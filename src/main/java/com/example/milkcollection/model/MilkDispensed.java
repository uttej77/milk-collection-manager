package com.example.milkcollection.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "milk_dispensed")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MilkDispensed {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vendor_id", nullable = false)
    private Vendor vendor;

    @Column(nullable = false)
    private String session; // MORNING or EVENING

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal milkQuantity;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal fatPercentage;

    @Column(nullable = false)
    private String dateTime;
}
