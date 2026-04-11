package com.example.milkcollection.controller;

import com.example.milkcollection.dto.CustomerSaleDto;
import com.example.milkcollection.service.CustomerSaleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/customer-sales")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CustomerSaleController {

    private final CustomerSaleService customerSaleService;

    @PostMapping
    public ResponseEntity<CustomerSaleDto> addSale(@Valid @RequestBody CustomerSaleDto saleDto) {
        return new ResponseEntity<>(customerSaleService.addSale(saleDto), HttpStatus.CREATED);
    }

    @GetMapping("/date-range")
    public ResponseEntity<List<CustomerSaleDto>> getSalesByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return ResponseEntity.ok(customerSaleService.getSalesByDateRange(start, end));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<CustomerSaleDto>> getSalesByCustomerId(@PathVariable Long customerId) {
        return ResponseEntity.ok(customerSaleService.getSalesByCustomerId(customerId));
    }
}
