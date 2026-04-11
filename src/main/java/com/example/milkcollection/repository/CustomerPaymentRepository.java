package com.example.milkcollection.repository;

import com.example.milkcollection.model.CustomerPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerPaymentRepository extends JpaRepository<CustomerPayment, Long> {

    List<CustomerPayment> findByCustomerIdOrderByPaymentDateDesc(Long customerId);

    @Query("SELECT SUM(cp.amount) FROM CustomerPayment cp WHERE cp.customer.id = :customerId")
    java.math.BigDecimal getTotalPaidByCustomerId(@Param("customerId") Long customerId);
}
