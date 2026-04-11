package com.example.milkcollection.service;

import com.example.milkcollection.dto.MilkDispensedDto;
import com.example.milkcollection.model.MilkDispensed;
import com.example.milkcollection.model.Vendor;
import com.example.milkcollection.repository.MilkDispensedRepository;
import com.example.milkcollection.repository.VendorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MilkDispensedService {

    private final MilkDispensedRepository milkDispensedRepository;
    private final VendorRepository vendorRepository;

    @Transactional
    public MilkDispensedDto addDispensedMilk(MilkDispensedDto dto) {
        Vendor vendor = vendorRepository.findById(dto.getVendorId())
                .orElseThrow(() -> new RuntimeException("Vendor not found"));

        MilkDispensed record = MilkDispensed.builder()
                .vendor(vendor)
                .session(dto.getSession())
                .milkQuantity(dto.getMilkQuantity())
                .fatPercentage(dto.getFatPercentage())
                .dateTime(dto.getDateTime() != null ? dto.getDateTime() : LocalDateTime.now().toString())
                .build();

        record = milkDispensedRepository.save(record);

        return MilkDispensedDto.builder()
                .id(record.getId())
                .vendorId(record.getVendor().getId())
                .vendorName(record.getVendor().getName())
                .session(record.getSession())
                .milkQuantity(record.getMilkQuantity())
                .fatPercentage(record.getFatPercentage())
                .dateTime(record.getDateTime())
                .build();
    }

    public List<MilkDispensedDto> getDispensedHistoryByVendor(Long vendorId) {
        List<MilkDispensed> records = milkDispensedRepository.findByVendorIdOrderByDateTimeDesc(vendorId);
        return records.stream()
                .map(record -> MilkDispensedDto.builder()
                        .id(record.getId())
                        .vendorId(record.getVendor().getId())
                        .vendorName(record.getVendor().getName())
                        .session(record.getSession())
                        .milkQuantity(record.getMilkQuantity())
                        .fatPercentage(record.getFatPercentage())
                        .dateTime(record.getDateTime())
                        .build())
                .collect(Collectors.toList());
    }
}
