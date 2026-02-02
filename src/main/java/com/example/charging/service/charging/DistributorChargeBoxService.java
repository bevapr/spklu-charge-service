package com.example.charging.service.charging;

import com.example.charging.dto.charging.DistributorChargeBoxRequest;
import com.example.charging.dto.charging.DistributorChargeBoxResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DistributorChargeBoxService {
    DistributorChargeBoxResponse createDistributor(DistributorChargeBoxRequest request);
    DistributorChargeBoxResponse updateDistributor(String id, DistributorChargeBoxRequest request);
    void deleteDistributor(String id);
    DistributorChargeBoxResponse getDistributorById(String id);
    Page<DistributorChargeBoxResponse> getAllDistributors(Pageable pageable);
}
