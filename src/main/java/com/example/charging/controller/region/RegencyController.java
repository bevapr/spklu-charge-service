package com.example.charging.controller.region;

import com.example.charging.dto.region.RegencyRequest;
import com.example.charging.dto.region.RegencyResponse;
import com.example.charging.service.region.RegencyService;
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
@RequestMapping("/api/region/regency")
@RequiredArgsConstructor
public class RegencyController {

    private final RegencyService regencyService;

    @PostMapping
    public ResponseEntity<RegencyResponse> createRegency(
            @Valid @RequestBody RegencyRequest request) {
        log.info("POST /api/region/regency - Creating regency: {} for province: {}",
                request.getRegencyName(), request.getProvinceId());

        RegencyResponse response = regencyService.createRegency(request);

        log.info("Regency created successfully - ID: {}, Name: {}",
                response.getRegencyId(), response.getRegencyName());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RegencyResponse> updateRegency(
            @PathVariable String id,
            @Valid @RequestBody RegencyRequest request) {
        log.info("PUT /api/region/regency/{} - Updating regency", id);

        RegencyResponse response = regencyService.updateRegency(id, request);

        log.info("Regency {} updated successfully", id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRegency(@PathVariable String id) {
        log.warn("DELETE /api/region/regency/{} - Deleting regency", id);
        regencyService.deleteRegency(id);
        log.info("Regency {} deleted successfully", id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegencyResponse> getRegencyById(@PathVariable String id) {
        log.debug("GET /api/region/regency/{} - Fetching regency details", id);
        RegencyResponse response = regencyService.getRegencyById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<RegencyResponse>> getAllRegencies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<RegencyResponse> response = regencyService.getAllRegencies(pageable);

        return ResponseEntity.ok(response);
    }

}