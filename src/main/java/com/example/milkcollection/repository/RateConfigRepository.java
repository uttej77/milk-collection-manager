package com.example.milkcollection.repository;

import com.example.milkcollection.model.RateConfig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RateConfigRepository extends JpaRepository<RateConfig, Long> {
    Optional<RateConfig> findByIsActiveTrue();
}
