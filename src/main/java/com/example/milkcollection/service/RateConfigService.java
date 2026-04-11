package com.example.milkcollection.service;

import com.example.milkcollection.dto.RateConfigDto;
import com.example.milkcollection.model.RateConfig;
import com.example.milkcollection.repository.RateConfigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RateConfigService {

    private final RateConfigRepository rateConfigRepository;

    @Transactional
    public RateConfigDto updateRateConfig(RateConfigDto dto) {
        rateConfigRepository.findByIsActiveTrue().ifPresent(config -> {
            config.setIsActive(false);
            rateConfigRepository.save(config);
        });

        RateConfig newConfig = RateConfig.builder()
                .ratePerFat(dto.getRatePerFat())
                .effectiveDate(LocalDateTime.now())
                .isActive(true)
                .build();
        
        newConfig = rateConfigRepository.save(newConfig);
        
        return mapToDto(newConfig);
    }

    public RateConfigDto getCurrentRateConfig() {
        RateConfig config = rateConfigRepository.findByIsActiveTrue()
                .orElseThrow(() -> new RuntimeException("No active rate configuration found"));
        return mapToDto(config);
    }

    private RateConfigDto mapToDto(RateConfig config) {
        return RateConfigDto.builder()
                .id(config.getId())
                .ratePerFat(config.getRatePerFat())
                .effectiveDate(config.getEffectiveDate())
                .isActive(config.getIsActive())
                .build();
    }
}
