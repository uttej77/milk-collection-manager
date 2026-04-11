package com.example.milkcollection.controller;

import com.example.milkcollection.dto.DailyReportDto;
import com.example.milkcollection.dto.FarmerReportDto;
import com.example.milkcollection.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/daily")
    public ResponseEntity<DailyReportDto> getDailyReport(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        if (date == null) {
            date = LocalDate.now();
        }
        return ResponseEntity.ok(reportService.getDailyReport(date));
    }

    @GetMapping("/farmers")
    public ResponseEntity<List<FarmerReportDto>> getAllFarmersReport() {
        return ResponseEntity.ok(reportService.getAllFarmersReport());
    }
}
