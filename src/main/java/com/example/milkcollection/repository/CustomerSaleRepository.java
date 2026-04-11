package com.example.milkcollection.repository;

import com.example.milkcollection.model.CustomerSale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CustomerSaleRepository extends JpaRepository<CustomerSale, Long> {

    List<CustomerSale> findByCustomerIdOrderByDateTimeDesc(Long customerId);

    @Query("SELECT SUM(cs.amount) FROM CustomerSale cs WHERE cs.customer.id = :customerId")
    java.math.BigDecimal getTotalSpentByCustomerId(@Param("customerId") Long customerId);

    @Query("SELECT cs FROM CustomerSale cs WHERE cs.dateTime >= :start AND cs.dateTime <= :end ORDER BY cs.dateTime DESC")
    List<CustomerSale> findSalesByDateRange(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
}
