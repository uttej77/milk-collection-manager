package com.example.milkcollection.controller;

import com.example.milkcollection.dto.FarmerDto;
import com.example.milkcollection.service.FarmerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/farmers")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // For development convenience
public class FarmerController {

    private final FarmerService farmerService;

    @PostMapping
    public ResponseEntity<FarmerDto> createFarmer(@Valid @RequestBody FarmerDto dto) {
        return new ResponseEntity<>(farmerService.createFarmer(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FarmerDto> updateFarmer(@PathVariable Long id, @Valid @RequestBody FarmerDto dto) {
        return ResponseEntity.ok(farmerService.updateFarmer(id, dto));
    }

    @GetMapping
    public ResponseEntity<List<FarmerDto>> getAllFarmers() {
        return ResponseEntity.ok(farmerService.getAllFarmers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FarmerDto> getFarmerById(@PathVariable Long id) {
        return ResponseEntity.ok(farmerService.getFarmerById(id));
    }
}
