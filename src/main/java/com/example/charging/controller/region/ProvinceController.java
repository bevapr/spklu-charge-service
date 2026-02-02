package com.example.charging.controller.region;

import com.example.charging.dto.region.ProvinceRequest;
import com.example.charging.dto.region.ProvinceResponse;
import com.example.charging.service.region.ProvinceService;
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
@RequestMapping("/api/province")
@RequiredArgsConstructor
public class ProvinceController {

    private final ProvinceService provinceService;

    @PostMapping
    public ResponseEntity<ProvinceResponse> createProvince(
            @Valid @RequestBody ProvinceRequest request) {
        log.info("POST /api/province - Creating province: {}", request.getProvinceName());
        ProvinceResponse response = provinceService.createProvince(request);
        log.info("Province created with id: {}", response.getProvinceId());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProvinceResponse> updateProvince(
            @PathVariable String id,
            @Valid @RequestBody ProvinceRequest request) {
        log.info("PUT /api/province/{} - Updating province", id);
        ProvinceResponse response = provinceService.updateProvince(id, request);
        log.info("Province {} updated successfully", id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProvince(@PathVariable String id) {
        log.warn("DELETE /api/province/{} - Deleting province", id);
        provinceService.deleteProvince(id);
        log.info("Province {} deleted successfully", id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProvinceResponse> getProvinceById(@PathVariable String id) {
        log.debug("GET /api/province/{} - Fetching province", id);
        ProvinceResponse response = provinceService.getProvinceById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<ProvinceResponse>> getAllProvinces(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<ProvinceResponse> response = provinceService.getAllProvinces(pageable);

        return ResponseEntity.ok(response);
    }
}

