package com.example.milkcollection.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "customer_sales")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerSale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(nullable = false)
    private LocalDateTime dateTime;

    @Column(name = "other_amount")
    private BigDecimal otherAmount;

    @Column(name = "milk_quantity")
    private BigDecimal milkQuantity;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(length = 500)
    private String description;
}
