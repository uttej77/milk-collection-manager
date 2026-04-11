package com.example.milkcollection.service;

import com.example.milkcollection.dto.CustomerPaymentDto;
import com.example.milkcollection.model.Customer;
import com.example.milkcollection.model.CustomerPayment;
import com.example.milkcollection.repository.CustomerPaymentRepository;
import com.example.milkcollection.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerPaymentService {

    private final CustomerPaymentRepository customerPaymentRepository;
    private final CustomerRepository customerRepository;

    @Transactional
    public CustomerPaymentDto addPayment(CustomerPaymentDto dto) {
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        CustomerPayment payment = CustomerPayment.builder()
                .customer(customer)
                .amount(dto.getAmount())
                .description(dto.getDescription())
                .build();

        payment = customerPaymentRepository.save(payment);
        return mapToDto(payment);
    }

    public List<CustomerPaymentDto> getPaymentsByCustomerId(Long customerId) {
        return customerPaymentRepository.findByCustomerIdOrderByPaymentDateDesc(customerId)
                .stream().map(this::mapToDto).collect(Collectors.toList());
    }

    private CustomerPaymentDto mapToDto(CustomerPayment payment) {
        return CustomerPaymentDto.builder()
                .id(payment.getId())
                .customerId(payment.getCustomer().getId())
                .customerName(payment.getCustomer().getName())
                .amount(payment.getAmount())
                .paymentDate(payment.getPaymentDate())
                .description(payment.getDescription())
                .build();
    }
}
