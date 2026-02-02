package com.example.charging.controller.charging;

import com.example.charging.dto.charging.DistributorChargeBoxRequest;
import com.example.charging.dto.charging.DistributorChargeBoxResponse;
import com.example.charging.service.charging.DistributorChargeBoxService;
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
@RequestMapping("/api/distributor")
@RequiredArgsConstructor
public class DistributorChargeBoxController {

    private final DistributorChargeBoxService distributorService;

    @PostMapping
    public ResponseEntity<DistributorChargeBoxResponse> createDistributor(
            @Valid @RequestBody DistributorChargeBoxRequest request) {
        log.info("POST /api/distributor - Creating Distributor: {}",
                request.getDistributor());

        DistributorChargeBoxResponse response = distributorService.createDistributor(request);

        log.info("Distributor created - ID: {}, Name: {}",
                response.getId(), response.getDistributor());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DistributorChargeBoxResponse> updateDistributor(
            @PathVariable String id,
            @Valid @RequestBody DistributorChargeBoxRequest request) {
        log.info("PUT /api/distributor/{} - Updating Distributor", id);

        DistributorChargeBoxResponse response = distributorService.updateDistributor(id, request);

        log.info("Distributor {} updated", id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDistributor(@PathVariable String id) {
        log.warn("DELETE /api/distributor/{} - Deleting Distributor", id);

        distributorService.deleteDistributor(id);

        log.info("Distributor {} deleted", id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DistributorChargeBoxResponse> getDistributorById(@PathVariable String id) {
        log.debug("GET /api/distributor/{} - Fetching Distributor", id);

        DistributorChargeBoxResponse response = distributorService.getDistributorById(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<DistributorChargeBoxResponse>> getAllDistributors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {

        if (search != null && !search.isEmpty()) {
            log.info("GET /api/distributor - page: {}, size: {}, search: {}",
                    page, size, search);
        } else {
            log.info("GET /api/distributor - page: {}, size: {}", page, size);
        }

        Pageable pageable = PageRequest.of(page, size);
        Page<DistributorChargeBoxResponse> response = distributorService.getAllDistributors(pageable);

        log.debug("Found {} Distributors", response.getNumberOfElements());
        return ResponseEntity.ok(response);
    }

}

