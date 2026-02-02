package com.example.charging.controller.region;

import com.example.charging.dto.region.DistrictRequest;
import com.example.charging.dto.region.DistrictResponse;
import com.example.charging.service.region.DistrictService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/region/district")
@RequiredArgsConstructor
public class DistrictController {

    private final DistrictService districtService;

    @PostMapping
    public ResponseEntity<DistrictResponse> createDistrict(
            @Valid @RequestBody DistrictRequest request) {
        log.info("POST /api/region/district - Creating district: {} for regency: {}",
                request.getDistrictName(), request.getRegencyId());

        DistrictResponse response = districtService.createDistrict(request);

        log.info("District created successfully - ID: {}, Name: {}",
                response.getDistrictId(), response.getDistrictName());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DistrictResponse> updateDistrict(
            @PathVariable String id,
            @Valid @RequestBody DistrictRequest request) {
        log.info("PUT /api/region/district/{} - Updating district", id);

        DistrictResponse response = districtService.updateDistrict(id, request);

        log.info("District {} updated successfully", id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDistrict(@PathVariable String id) {
        log.warn("DELETE /api/region/district/{} - Deleting district", id);

        districtService.deleteDistrict(id);

        log.info("District {} deleted successfully", id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DistrictResponse> getDistrictById(@PathVariable String id) {
        log.debug("GET /api/region/district/{} - Fetching district details", id);

        DistrictResponse response = districtService.getDistrictById(id);

        log.debug("District found - ID: {}, Name: {}",
                response.getDistrictId(), response.getDistrictName());
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<DistrictResponse>> getAllDistricts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        log.info("GET /api/region/district - page: {}, size: {}", page, size);

        Pageable pageable = PageRequest.of(page, size);
        Page<DistrictResponse> response = districtService.getAllDistricts(pageable);

        log.debug("Found {} districts on page {}",
                response.getNumberOfElements(), pageable.getPageNumber());
        return ResponseEntity.ok(response);
    }

}