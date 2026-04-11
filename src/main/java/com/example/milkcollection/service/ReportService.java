package com.example.milkcollection.service;

import com.example.milkcollection.dto.DailyReportDto;
import com.example.milkcollection.dto.FarmerReportDto;
import com.example.milkcollection.model.Debt;
import com.example.milkcollection.model.Farmer;
import com.example.milkcollection.model.MilkCollection;
import com.example.milkcollection.repository.DebtRepository;
import com.example.milkcollection.repository.FarmerRepository;
import com.example.milkcollection.repository.MilkCollectionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final MilkCollectionRepository milkCollectionRepository;
    private final DebtRepository debtRepository;
    private final FarmerRepository farmerRepository;

    public DailyReportDto getDailyReport(LocalDate date) {
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(LocalTime.MAX);

        List<MilkCollection> dailyCollections = milkCollectionRepository
                .findCollectionsByDateRange(startOfDay, endOfDay);

        BigDecimal totalMilkQuantity = dailyCollections.stream()
                .map(MilkCollection::getMilkQuantity)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalEarnings = dailyCollections.stream()
                .map(MilkCollection::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long uniqueFarmers = dailyCollections.stream()
                .map(mc -> mc.getFarmer().getId())
                .distinct()
                .count();

        BigDecimal morningMilkQuantity = dailyCollections.stream()
                .filter(c -> "MORNING".equalsIgnoreCase(String.valueOf(c.getSession())))
                .map(MilkCollection::getMilkQuantity)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal morningEarnings = dailyCollections.stream()
                .filter(c -> "MORNING".equalsIgnoreCase(String.valueOf(c.getSession())))
                .map(MilkCollection::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal eveningMilkQuantity = dailyCollections.stream()
                .filter(c -> "EVENING".equalsIgnoreCase(String.valueOf(c.getSession())))
                .map(MilkCollection::getMilkQuantity)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal eveningEarnings = dailyCollections.stream()
                .filter(c -> "EVENING".equalsIgnoreCase(String.valueOf(c.getSession())))
                .map(MilkCollection::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return DailyReportDto.builder()
                .date(date)
                .totalMilkQuantity(totalMilkQuantity)
                .totalEarnings(totalEarnings)
                .totalFarmers(uniqueFarmers)
                .morningMilkQuantity(morningMilkQuantity)
                .morningEarnings(morningEarnings)
                .eveningMilkQuantity(eveningMilkQuantity)
                .eveningEarnings(eveningEarnings)
                .build();
    }

    public List<FarmerReportDto> getAllFarmersReport() {
        List<Farmer> farmers = farmerRepository.findAll();
        
        return farmers.stream().map(farmer -> {
            List<MilkCollection> collections = milkCollectionRepository
                    .findByFarmerIdOrderByDateTimeDesc(farmer.getId());
            List<Debt> debts = debtRepository
                    .findByFarmerIdOrderByDateTimeDesc(farmer.getId());

            BigDecimal totalMilkQuantity = collections.stream()
                    .map(MilkCollection::getMilkQuantity)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal totalEarnings = collections.stream()
                    .map(MilkCollection::getTotalAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal totalDebt = debts.stream()
                    .map(Debt::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            return FarmerReportDto.builder()
                    .farmerId(farmer.getId())
                    .farmerName(farmer.getName())
                    .totalMilkQuantity(totalMilkQuantity)
                    .totalEarnings(totalEarnings)
                    .totalDebt(totalDebt)
                    .build();
        }).collect(Collectors.toList());
    }
}
