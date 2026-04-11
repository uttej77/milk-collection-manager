package com.example.milkcollection.repository;

import com.example.milkcollection.model.MilkCollection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface MilkCollectionRepository extends JpaRepository<MilkCollection, Long> {

    List<MilkCollection> findByFarmerIdOrderByDateTimeDesc(Long farmerId);

    List<MilkCollection> findByFarmerIdAndDateTimeBetweenOrderByDateTimeDesc(
            Long farmerId, LocalDateTime startDate, LocalDateTime endDate);

    // Sum of milk by date, etc., can be added here or via service logic
    @Query("SELECT mc FROM MilkCollection mc WHERE mc.dateTime >= :start AND mc.dateTime <= :end")
    List<MilkCollection> findCollectionsByDateRange(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
}
