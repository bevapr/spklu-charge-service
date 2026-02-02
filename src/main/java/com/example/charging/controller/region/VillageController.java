package com.example.charging.controller.region;


import com.example.charging.dto.region.VillageRequest;
import com.example.charging.dto.region.VillageResponse;
import com.example.charging.service.region.VillageService;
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
@RequestMapping("/api/region/village")
@RequiredArgsConstructor
public class VillageController {

    private final VillageService villageService;

    @PostMapping
    public ResponseEntity<VillageResponse> createVillage(
            @Valid @RequestBody VillageRequest request) {
        log.info("POST /api/region/village - Creating village: {} for district: {}",
                request.getVillageName(), request.getDistrictId());

        VillageResponse response = villageService.createVillage(request);

        log.info("Village created successfully - ID: {}, Name: {}",
                response.getVillageId(), response.getVillageName());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VillageResponse> updateVillage(
            @PathVariable String id,
            @Valid @RequestBody VillageRequest request) {
        log.info("PUT /api/region/village/{} - Updating village", id);

        VillageResponse response = villageService.updateVillage(id, request);

        log.info("Village {} updated successfully", id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVillage(@PathVariable String id) {
        log.warn("DELETE /api/region/village/{} - Deleting village", id);

        villageService.deleteVillage(id);

        log.info("Village {} deleted successfully", id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<VillageResponse> getVillageById(@PathVariable String id) {
        log.debug("GET /api/region/village/{} - Fetching village details", id);

        VillageResponse response = villageService.getVillageById(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<VillageResponse>> getAllVillages(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        log.info("GET /api/region/village - page: {}, size: {}", page, size);

        Pageable pageable = PageRequest.of(page, size);
        Page<VillageResponse> response = villageService.getAllVillages(pageable);

        return ResponseEntity.ok(response);
    }

}