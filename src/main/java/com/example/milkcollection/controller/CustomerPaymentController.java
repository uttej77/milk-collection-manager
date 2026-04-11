package com.example.milkcollection.controller;

import com.example.milkcollection.dto.CustomerPaymentDto;
import com.example.milkcollection.service.CustomerPaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer-payments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CustomerPaymentController {

    private final CustomerPaymentService customerPaymentService;

    @PostMapping
    public ResponseEntity<CustomerPaymentDto> addPayment(@Valid @RequestBody CustomerPaymentDto dto) {
        return ResponseEntity.ok(customerPaymentService.addPayment(dto));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<CustomerPaymentDto>> getPaymentsByCustomer(@PathVariable Long customerId) {
        return ResponseEntity.ok(customerPaymentService.getPaymentsByCustomerId(customerId));
    }
}
