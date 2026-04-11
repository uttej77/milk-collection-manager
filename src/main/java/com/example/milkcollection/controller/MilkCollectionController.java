package com.example.milkcollection.controller;

import com.example.milkcollection.dto.MilkCollectionDto;
import com.example.milkcollection.service.MilkCollectionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/collections")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MilkCollectionController {

    private final MilkCollectionService milkCollectionService;

    @PostMapping
    public ResponseEntity<MilkCollectionDto> addCollection(@Valid @RequestBody MilkCollectionDto dto) {
        return new ResponseEntity<>(milkCollectionService.addCollection(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MilkCollectionDto> updateCollection(@PathVariable Long id, @Valid @RequestBody MilkCollectionDto dto) {
        return ResponseEntity.ok(milkCollectionService.updateCollection(id, dto));
    }

    @GetMapping("/farmer/{farmerId}")
    public ResponseEntity<List<MilkCollectionDto>> getFarmerHistory(@PathVariable Long farmerId) {
        return ResponseEntity.ok(milkCollectionService.getFarmerMilkHistory(farmerId));
    }

    @GetMapping("/farmer/{farmerId}/filter")
    public ResponseEntity<List<MilkCollectionDto>> getFarmerHistoryByDateRange(
            @PathVariable Long farmerId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return ResponseEntity.ok(milkCollectionService.getFarmerMilkHistoryByDateRange(farmerId, start, end));
    }

    @GetMapping("/date-range")
    public ResponseEntity<List<MilkCollectionDto>> getCollectionsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return ResponseEntity.ok(milkCollectionService.getCollectionsByDateRange(start, end));
    }
}
