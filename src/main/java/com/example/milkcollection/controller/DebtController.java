package com.example.milkcollection.controller;

import com.example.milkcollection.dto.DebtDto;
import com.example.milkcollection.service.DebtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/debts")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DebtController {

    private final DebtService debtService;

    @PostMapping
    public ResponseEntity<DebtDto> addDebt(@Valid @RequestBody DebtDto dto) {
        return new ResponseEntity<>(debtService.addDebt(dto), HttpStatus.CREATED);
    }

    @GetMapping("/farmer/{farmerId}")
    public ResponseEntity<List<DebtDto>> getDebtHistory(@PathVariable Long farmerId) {
        return ResponseEntity.ok(debtService.getDebtHistoryByFarmer(farmerId));
    }
}
