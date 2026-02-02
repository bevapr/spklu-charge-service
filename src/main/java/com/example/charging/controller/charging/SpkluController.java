package com.example.charging.controller.charging;

import com.example.charging.dto.charging.SpkluRequest;
import com.example.charging.dto.charging.SpkluResponse;
import com.example.charging.service.charging.SpkluService;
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
@RequestMapping("/api/spklu")
@RequiredArgsConstructor
public class SpkluController {

    private final SpkluService spkluService;

    @PostMapping
    public ResponseEntity<SpkluResponse> createSpklu(
            @Valid @RequestBody SpkluRequest request) {
        log.info("POST /api/spklu - Creating SPKLU: {}", request.getNamaSpklu());

        SpkluResponse response = spkluService.createSpklu(request);

        log.info("SPKLU created - ID: {}, Name: {}",
                response.getId(), response.getNamaSpklu());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SpkluResponse> updateSpklu(
            @PathVariable Long id,
            @Valid @RequestBody SpkluRequest request) {
        log.info("PUT /api/spklu/{} - Updating SPKLU", id);

        SpkluResponse response = spkluService.updateSpklu(id, request);

        log.info("SPKLU {} updated", id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSpklu(@PathVariable Long id) {
        log.warn("DELETE /api/spklu/{} - Deleting SPKLU", id);

        spkluService.deleteSpklu(id);

        log.info("SPKLU {} deleted", id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SpkluResponse> getSpkluById(@PathVariable Long id) {
        log.debug("GET /api/spklu/{} - Fetching SPKLU", id);

        SpkluResponse response = spkluService.getSpkluById(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<SpkluResponse>> getAllSpklu(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        log.info("GET /api/spklu - page: {}, size: {}", page, size);

        Pageable pageable = PageRequest.of(page, size);
        Page<SpkluResponse> response = spkluService.getAllSpklu(pageable);

        log.debug("Found {} SPKLU", response.getNumberOfElements());
        return ResponseEntity.ok(response);
    }

}
