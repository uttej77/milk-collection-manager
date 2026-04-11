package com.example.milkcollection.repository;

import com.example.milkcollection.model.MilkDispensed;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MilkDispensedRepository extends JpaRepository<MilkDispensed, Long> {
    List<MilkDispensed> findByVendorIdOrderByDateTimeDesc(Long vendorId);
}
