package com.example.milkcollection.service;

import com.example.milkcollection.dto.FarmerDto;
import com.example.milkcollection.model.Farmer;
import com.example.milkcollection.repository.FarmerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FarmerService {

    private final FarmerRepository farmerRepository;

    public FarmerDto createFarmer(FarmerDto dto) {
        Farmer farmer = Farmer.builder()
                .name(dto.getName())
                .phoneNumber(dto.getPhoneNumber())
                .village(dto.getVillage())
                .ratePerFat(dto.getRatePerFat())
                .rateType(dto.getRateType() != null ? com.example.milkcollection.model.enums.RateType.valueOf(dto.getRateType()) : null)
                .ratePerLiter(dto.getRatePerLiter())
                .id(dto.getId())
                .build();
        farmer = farmerRepository.save(farmer);
        return mapToDto(farmer);
    }

    public FarmerDto updateFarmer(Long id, FarmerDto dto) {
        Farmer farmer = farmerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Farmer not found"));
        
        farmer.setName(dto.getName());
        farmer.setPhoneNumber(dto.getPhoneNumber());
        farmer.setVillage(dto.getVillage());
        farmer.setRatePerFat(dto.getRatePerFat());
        farmer.setRateType(dto.getRateType() != null ? com.example.milkcollection.model.enums.RateType.valueOf(dto.getRateType()) : null);
        farmer.setRatePerLiter(dto.getRatePerLiter());
        
        farmer = farmerRepository.save(farmer);
        return mapToDto(farmer);
    }

    public List<FarmerDto> getAllFarmers() {
        return farmerRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public FarmerDto getFarmerById(Long id) {
        Farmer farmer = farmerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Farmer not found"));
        return mapToDto(farmer);
    }

    private FarmerDto mapToDto(Farmer farmer) {
        return FarmerDto.builder()
                .id(farmer.getId())
                .name(farmer.getName())
                .phoneNumber(farmer.getPhoneNumber())
                .village(farmer.getVillage())
                .ratePerFat(farmer.getRatePerFat())
                .rateType(farmer.getRateType() != null ? farmer.getRateType().name() : null)
                .ratePerLiter(farmer.getRatePerLiter())
                .build();
    }
}
