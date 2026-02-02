package com.example.charging.service.charging;

import com.example.charging.dto.charging.SpkluRequest;
import com.example.charging.dto.charging.SpkluResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SpkluService {
    SpkluResponse createSpklu(SpkluRequest request);
    SpkluResponse getSpkluById(Long id);
    Page<SpkluResponse> getAllSpklu(Pageable pageable);
    SpkluResponse updateSpklu(Long id, SpkluRequest request);
    void deleteSpklu(Long id);
}
