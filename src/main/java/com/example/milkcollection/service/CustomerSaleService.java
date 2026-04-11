package com.example.milkcollection.service;

import com.example.milkcollection.dto.CustomerSaleDto;
import com.example.milkcollection.model.Customer;
import com.example.milkcollection.model.CustomerSale;
import com.example.milkcollection.repository.CustomerRepository;
import com.example.milkcollection.repository.CustomerSaleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerSaleService {

    private final CustomerSaleRepository customerSaleRepository;
    private final CustomerRepository customerRepository;

    @Transactional
    public CustomerSaleDto addSale(CustomerSaleDto dto) {
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        BigDecimal milkQty = dto.getMilkQuantity() != null ? dto.getMilkQuantity() : BigDecimal.ZERO;
        BigDecimal milkAmount = milkQty.multiply(customer.getRatePerLiter());
        BigDecimal otherAmt = dto.getOtherAmount() != null ? dto.getOtherAmount() : BigDecimal.ZERO;
        BigDecimal totalAmount = milkAmount.add(otherAmt);

        CustomerSale sale = CustomerSale.builder()
                .customer(customer)
                .dateTime(dto.getDateTime() != null ? dto.getDateTime() : LocalDateTime.now())
                .otherAmount(otherAmt)
                .milkQuantity(dto.getMilkQuantity())
                .amount(totalAmount)
                .description(dto.getDescription())
                .build();

        sale = customerSaleRepository.save(sale);
        return mapToDto(sale);
    }

    public List<CustomerSaleDto> getSalesByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return customerSaleRepository.findSalesByDateRange(startDate, endDate).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<CustomerSaleDto> getSalesByCustomerId(Long customerId) {
        return customerSaleRepository.findByCustomerIdOrderByDateTimeDesc(customerId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private CustomerSaleDto mapToDto(CustomerSale sale) {
        return CustomerSaleDto.builder()
                .id(sale.getId())
                .customerId(sale.getCustomer().getId())
                .customerName(sale.getCustomer().getName())
                .dateTime(sale.getDateTime())
                .otherAmount(sale.getOtherAmount())
                .milkQuantity(sale.getMilkQuantity())
                .amount(sale.getAmount())
                .description(sale.getDescription())
                .build();
    }
}
