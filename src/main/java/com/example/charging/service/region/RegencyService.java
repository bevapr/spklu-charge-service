package com.example.charging.service.region;

import com.example.charging.dto.region.RegencyRequest;
import com.example.charging.dto.region.RegencyResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface RegencyService {
    RegencyResponse createRegency(RegencyRequest request);
    RegencyResponse getRegencyById(String id);
    Page<RegencyResponse> getAllRegencies(Pageable pageable);
    RegencyResponse updateRegency(String id, RegencyRequest request);
    void deleteRegency(String id);
}
