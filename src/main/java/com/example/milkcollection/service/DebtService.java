package com.example.milkcollection.service;

import com.example.milkcollection.dto.DebtDto;
import com.example.milkcollection.model.Debt;
import com.example.milkcollection.model.Farmer;
import com.example.milkcollection.repository.DebtRepository;
import com.example.milkcollection.repository.FarmerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DebtService {

    private final DebtRepository debtRepository;
    private final FarmerRepository farmerRepository;

    public DebtDto addDebt(DebtDto dto) {
        Farmer farmer = farmerRepository.findById(dto.getFarmerId())
                .orElseThrow(() -> new RuntimeException("Farmer not found"));

        Debt debt = Debt.builder()
                .farmer(farmer)
                .amount(dto.getAmount())
                .description(dto.getDescription())
                .dateTime(dto.getDateTime() != null ? dto.getDateTime() : LocalDateTime.now())
                .build();

        debt = debtRepository.save(debt);
        return mapToDto(debt);
    }

    public List<DebtDto> getDebtHistoryByFarmer(Long farmerId) {
        return debtRepository.findByFarmerIdOrderByDateTimeDesc(farmerId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private DebtDto mapToDto(Debt debt) {
        return DebtDto.builder()
                .id(debt.getId())
                .farmerId(debt.getFarmer().getId())
                .farmerName(debt.getFarmer().getName())
                .amount(debt.getAmount())
                .description(debt.getDescription())
                .dateTime(debt.getDateTime())
                .build();
    }
}
