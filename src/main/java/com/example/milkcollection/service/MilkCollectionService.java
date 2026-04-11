package com.example.milkcollection.service;

import com.example.milkcollection.dto.MilkCollectionDto;
import com.example.milkcollection.model.Farmer;
import com.example.milkcollection.model.MilkCollection;
import com.example.milkcollection.repository.FarmerRepository;
import com.example.milkcollection.repository.MilkCollectionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MilkCollectionService {

    private final MilkCollectionRepository milkCollectionRepository;
    private final FarmerRepository farmerRepository;

    @Transactional
    public MilkCollectionDto addCollection(MilkCollectionDto dto) {
        Farmer farmer = farmerRepository.findById(dto.getFarmerId())
                .orElseThrow(() -> new RuntimeException("Farmer not found"));

        com.example.milkcollection.model.enums.RateType activeType = farmer.getRateType();
        BigDecimal totalAmount;
        BigDecimal activeFatRate = farmer.getRatePerFat();
        BigDecimal activeLiterRate = farmer.getRatePerLiter();

        if (com.example.milkcollection.model.enums.RateType.LITER.equals(activeType)) {
            if (activeLiterRate == null) {
                throw new RuntimeException("Rate per liter is not configured for this farmer.");
            }
            totalAmount = dto.getMilkQuantity().multiply(activeLiterRate);
        } else {
            if (activeFatRate == null) {
                throw new RuntimeException("Rate per fat is not configured for this farmer.");
            }
            totalAmount = dto.getMilkQuantity()
                    .multiply(dto.getFatPercentage())
                    .multiply(activeFatRate);
        }

        MilkCollection collection = MilkCollection.builder()
                .farmer(farmer)
                .dateTime(dto.getDateTime() != null ? dto.getDateTime() : LocalDateTime.now())
                .session(dto.getSession())
                .milkQuantity(dto.getMilkQuantity())
                .fatPercentage(dto.getFatPercentage())
                .ratePerFat(com.example.milkcollection.model.enums.RateType.LITER.equals(activeType) ? null : activeFatRate)
                .ratePerLiter(com.example.milkcollection.model.enums.RateType.LITER.equals(activeType) ? activeLiterRate : null)
                .appliedRateType(activeType != null ? activeType : com.example.milkcollection.model.enums.RateType.FAT)
                .totalAmount(totalAmount)
                .build();

        collection = milkCollectionRepository.save(collection);
        return mapToDto(collection);
    }

    @Transactional
    public MilkCollectionDto updateCollection(Long id, MilkCollectionDto dto) {
        MilkCollection collection = milkCollectionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Collection not found"));
        Farmer farmer = collection.getFarmer();

        com.example.milkcollection.model.enums.RateType activeType = farmer.getRateType();
        BigDecimal totalAmount;
        BigDecimal activeFatRate = farmer.getRatePerFat();
        BigDecimal activeLiterRate = farmer.getRatePerLiter();

        if (com.example.milkcollection.model.enums.RateType.LITER.equals(activeType)) {
            if (activeLiterRate == null) {
                throw new RuntimeException("Rate per liter is not configured for this farmer.");
            }
            totalAmount = dto.getMilkQuantity().multiply(activeLiterRate);
        } else {
            if (activeFatRate == null) {
                throw new RuntimeException("Rate per fat is not configured for this farmer.");
            }
            totalAmount = dto.getMilkQuantity()
                    .multiply(dto.getFatPercentage())
                    .multiply(activeFatRate);
        }

        collection.setSession(dto.getSession());
        collection.setMilkQuantity(dto.getMilkQuantity());
        collection.setFatPercentage(dto.getFatPercentage());
        collection.setRatePerFat(com.example.milkcollection.model.enums.RateType.LITER.equals(activeType) ? null : activeFatRate);
        collection.setRatePerLiter(com.example.milkcollection.model.enums.RateType.LITER.equals(activeType) ? activeLiterRate : null);
        collection.setAppliedRateType(activeType != null ? activeType : com.example.milkcollection.model.enums.RateType.FAT);
        collection.setTotalAmount(totalAmount);

        collection = milkCollectionRepository.save(collection);
        return mapToDto(collection);
    }

    public List<MilkCollectionDto> getFarmerMilkHistory(Long farmerId) {
        return milkCollectionRepository.findByFarmerIdOrderByDateTimeDesc(farmerId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<MilkCollectionDto> getFarmerMilkHistoryByDateRange(Long farmerId, LocalDateTime startDate, LocalDateTime endDate) {
        return milkCollectionRepository.findByFarmerIdAndDateTimeBetweenOrderByDateTimeDesc(farmerId, startDate, endDate).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<MilkCollectionDto> getCollectionsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        return milkCollectionRepository.findCollectionsByDateRange(startDate, endDate).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private MilkCollectionDto mapToDto(MilkCollection collection) {
        return MilkCollectionDto.builder()
                .id(collection.getId())
                .farmerId(collection.getFarmer().getId())
                .farmerName(collection.getFarmer().getName())
                .session(collection.getSession())
                .milkQuantity(collection.getMilkQuantity())
                .fatPercentage(collection.getFatPercentage())
                .ratePerFat(collection.getRatePerFat())
                .ratePerLiter(collection.getRatePerLiter())
                .appliedRateType(collection.getAppliedRateType() != null ? collection.getAppliedRateType().name() : null)
                .totalAmount(collection.getTotalAmount())
                .dateTime(collection.getDateTime())
                .build();
    }
}
