package com.example.milkcollection.repository;

import com.example.milkcollection.model.Debt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DebtRepository extends JpaRepository<Debt, Long> {
    List<Debt> findByFarmerIdOrderByDateTimeDesc(Long farmerId);
}
