package com.example.milkcollection.controller;

import com.example.milkcollection.dto.MilkDispensedDto;
import com.example.milkcollection.service.MilkDispensedService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dispensed")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MilkDispensedController {

    private final MilkDispensedService milkDispensedService;

    @PostMapping
    public ResponseEntity<MilkDispensedDto> dispenseMilk(@RequestBody MilkDispensedDto dto) {
        return ResponseEntity.ok(milkDispensedService.addDispensedMilk(dto));
    }

    @GetMapping("/vendor/{vendorId}")
    public ResponseEntity<List<MilkDispensedDto>> getVendorHistory(@PathVariable Long vendorId) {
        return ResponseEntity.ok(milkDispensedService.getDispensedHistoryByVendor(vendorId));
    }
}
