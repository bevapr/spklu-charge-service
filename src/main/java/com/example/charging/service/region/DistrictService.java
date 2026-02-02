package com.example.charging.service.region;

import com.example.charging.dto.region.DistrictRequest;
import com.example.charging.dto.region.DistrictResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DistrictService {
    DistrictResponse createDistrict(DistrictRequest request);
    DistrictResponse updateDistrict(String id, DistrictRequest request);
    DistrictResponse getDistrictById(String id);
    void deleteDistrict(String id);
    Page<DistrictResponse> getAllDistricts(Pageable pageable);

}
