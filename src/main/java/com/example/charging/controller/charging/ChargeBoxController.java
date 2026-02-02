package com.example.charging.controller.charging;

import com.example.charging.dto.charging.ChargeBoxRequest;
import com.example.charging.dto.charging.ChargeBoxResponse;
import com.example.charging.service.charging.ChargeBoxService;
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
@RequestMapping("/api/charge-box")
@RequiredArgsConstructor
public class ChargeBoxController {

    private final ChargeBoxService chargeBoxService;

    @PostMapping
    public ResponseEntity<ChargeBoxResponse> createChargeBox(
            @Valid @RequestBody ChargeBoxRequest request) {
        log.info("POST /api/charge-box - Creating ChargeBox: {}", request.getNamaChargebox());

        ChargeBoxResponse response = chargeBoxService.createChargeBox(request);

        log.info("ChargeBox created - ID: {}, Name: {}",
                response.getId(), response.getNamaChargebox());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ChargeBoxResponse> updateChargeBox(
            @PathVariable String id,
            @Valid @RequestBody ChargeBoxRequest request) {
        log.info("PUT /api/charge-box/{} - Updating ChargeBox", id);

        ChargeBoxResponse response = chargeBoxService.updateChargeBox(id, request);

        log.info("ChargeBox {} updated", id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteChargeBox(@PathVariable String id) {
        log.warn("DELETE /api/charge-box/{} - Deleting ChargeBox", id);

        chargeBoxService.deleteChargeBox(id);

        log.info("ChargeBox {} deleted", id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChargeBoxResponse> getChargeBoxById(@PathVariable String id) {
        log.debug("GET /api/charge-box/{} - Fetching ChargeBox", id);

        ChargeBoxResponse response = chargeBoxService.getChargeBoxById(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<ChargeBoxResponse>> getAllChargeBoxes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        log.info("GET /api/charge-box - page: {}, size: {}", page, size);

        Pageable pageable = PageRequest.of(page, size);
        Page<ChargeBoxResponse> response = chargeBoxService.getAllChargeBoxes(pageable);

        log.debug("Found {} ChargeBoxes", response.getNumberOfElements());
        return ResponseEntity.ok(response);
    }

}