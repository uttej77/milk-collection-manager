package com.example.milkcollection.service;

import com.example.milkcollection.dto.CustomerDto;
import com.example.milkcollection.model.Customer;
import com.example.milkcollection.repository.CustomerRepository;
import com.example.milkcollection.repository.CustomerSaleRepository;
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
        return CustomerDto.builder()
                .id(customer.getId())
                .name(customer.getName())
                .phone(customer.getPhone())
                .ratePerLiter(customer.getRatePerLiter())
                .totalSpent(totalSpent != null ? totalSpent : java.math.BigDecimal.ZERO)
                .build();
    }
}
