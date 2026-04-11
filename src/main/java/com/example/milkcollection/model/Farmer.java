package com.example.milkcollection.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "farmers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Farmer {
    @Id
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "phone_number")
    private String phoneNumber;

    private String village;

    @Column(name = "rate_per_fat")
    private java.math.BigDecimal ratePerFat;

    @Enumerated(EnumType.STRING)
    @Column(name = "rate_type")
    private com.example.milkcollection.model.enums.RateType rateType;

    @Column(name = "rate_per_liter")
    private java.math.BigDecimal ratePerLiter;
}
