package com.example.charging.service.region;

import com.example.charging.dto.region.VillageRequest;
import com.example.charging.dto.region.VillageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface VillageService {
    VillageResponse createVillage(VillageRequest request);
    VillageResponse getVillageById(String id);
    Page<VillageResponse> getAllVillages(Pageable pageable);
    VillageResponse updateVillage(String id, VillageRequest request);
    void deleteVillage(String id);
}