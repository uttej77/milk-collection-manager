package com.example.milkcollection.service;

import com.example.milkcollection.dto.CustomerDto;
import com.example.milkcollection.model.Customer;
import com.example.milkcollection.repository.CustomerRepository;
import com.example.milkcollection.repository.CustomerSaleRepository;
import com.example.milkcollection.repository.CustomerPaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerSaleRepository customerSaleRepository;
    private final CustomerPaymentRepository customerPaymentRepository;

    @Transactional
    public CustomerDto createCustomer(CustomerDto dto) {
        Customer customer = Customer.builder()
                .name(dto.getName())
                .phone(dto.getPhone())
                .ratePerLiter(dto.getRatePerLiter())
                .build();
        customer = customerRepository.save(customer);
        return mapToDto(customer);
    }

    public List<CustomerDto> getAllCustomers() {
        return customerRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private CustomerDto mapToDto(Customer customer) {
        java.math.BigDecimal totalSpent = customerSaleRepository.getTotalSpentByCustomerId(customer.getId());
        java.math.BigDecimal totalPaid = customerPaymentRepository.getTotalPaidByCustomerId(customer.getId());
        
        java.math.BigDecimal spent = totalSpent != null ? totalSpent : java.math.BigDecimal.ZERO;
        java.math.BigDecimal paid = totalPaid != null ? totalPaid : java.math.BigDecimal.ZERO;
        java.math.BigDecimal outstandingBalance = spent.subtract(paid);

        return CustomerDto.builder()
                .id(customer.getId())
                .name(customer.getName())
                .phone(customer.getPhone())
                .ratePerLiter(customer.getRatePerLiter())
                .totalSpent(outstandingBalance)
                .build();
    }
}
