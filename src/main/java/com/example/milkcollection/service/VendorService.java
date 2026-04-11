package com.example.milkcollection.service;

import com.example.milkcollection.dto.VendorDto;
import com.example.milkcollection.model.Vendor;
import com.example.milkcollection.repository.VendorRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VendorService {

    private final VendorRepository vendorRepository;

    @PostConstruct
    public void initDefaultVendors() {
        String[] defaultVendors = {"Heritage", "Jersy", "Sangam"};
        for (String vName : defaultVendors) {
            if (vendorRepository.findByName(vName).isEmpty()) {
                vendorRepository.save(Vendor.builder().name(vName).build());
            }
        }
    }

    public List<VendorDto> getAllVendors() {
        return vendorRepository.findAll().stream()
                .map(v -> VendorDto.builder()
                        .id(v.getId())
                        .name(v.getName())
                        .build())
                .collect(Collectors.toList());
    }
}
