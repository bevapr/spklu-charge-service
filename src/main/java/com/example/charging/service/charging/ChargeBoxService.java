package com.example.charging.service.charging;

import com.example.charging.dto.charging.ChargeBoxRequest;
import com.example.charging.dto.charging.ChargeBoxResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ChargeBoxService {
    ChargeBoxResponse createChargeBox(ChargeBoxRequest request);
    ChargeBoxResponse getChargeBoxById(String id);
    Page<ChargeBoxResponse> getAllChargeBoxes(Pageable pageable);
    ChargeBoxResponse updateChargeBox(String id, ChargeBoxRequest request);
    void deleteChargeBox(String id);
}