package com.example.milkcollection.controller;

import com.example.milkcollection.dto.RateConfigDto;
import com.example.milkcollection.service.RateConfigService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/rates")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RateConfigController {

    private final RateConfigService rateConfigService;

    @PostMapping
    public ResponseEntity<RateConfigDto> updateRate(@Valid @RequestBody RateConfigDto dto) {
        return ResponseEntity.ok(rateConfigService.updateRateConfig(dto));
    }

    @GetMapping("/current")
    public ResponseEntity<RateConfigDto> getCurrentRate() {
        return ResponseEntity.ok(rateConfigService.getCurrentRateConfig());
    }
}
