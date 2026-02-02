package com.example.charging.service.region;

import com.example.charging.dto.region.ProvinceRequest;
import com.example.charging.dto.region.ProvinceResponse;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

public interface ProvinceService {
    ProvinceResponse createProvince(ProvinceRequest request);
    ProvinceResponse getProvinceById(String id);
    Page<ProvinceResponse> getAllProvinces(Pageable pageable);
    ProvinceResponse updateProvince(String id, ProvinceRequest request);
    void deleteProvince(String id);
}
