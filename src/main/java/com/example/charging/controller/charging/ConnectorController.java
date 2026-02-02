package com.example.charging.controller.charging;

import com.example.charging.dto.charging.ConnectorRequest;
import com.example.charging.dto.charging.ConnectorResponse;
import com.example.charging.service.charging.ConnectorService;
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
@RequestMapping("/api/connector")
@RequiredArgsConstructor
public class ConnectorController {

    private final ConnectorService connectorService;

    @PostMapping
    public ResponseEntity<ConnectorResponse> createConnector(
            @Valid @RequestBody ConnectorRequest request) {
        log.info("POST /api/connector - Creating Connector: {} for ChargeBox: {}",
                request.getNamaConnector(), request.getChargeboxId());

        ConnectorResponse response = connectorService.createConnector(request);

        log.info("Connector created - ID: {}, Name: {}",
                response.getId(), response.getNamaConnector());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ConnectorResponse> updateConnector(
            @PathVariable String id,
            @Valid @RequestBody ConnectorRequest request) {
        log.info("PUT /api/connector/{} - Updating Connector", id);

        ConnectorResponse response = connectorService.updateConnector(id, request);

        log.info("Connector {} updated", id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteConnector(@PathVariable String id) {
        log.warn("DELETE /api/connector/{} - Deleting Connector", id);

        connectorService.deleteConnector(id);

        log.info("Connector {} deleted", id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ConnectorResponse> getConnectorById(@PathVariable String id) {
        log.debug("GET /api/connector/{} - Fetching Connector", id);

        ConnectorResponse response = connectorService.getConnectorById(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<Page<ConnectorResponse>> getAllConnectors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String chargeboxId) {

        if (chargeboxId != null && !chargeboxId.isEmpty()) {
            log.info("GET /api/connector - page: {}, size: {}, chargeboxId: {}",
                    page, size, chargeboxId);
        } else {
            log.info("GET /api/connector - page: {}, size: {}", page, size);
        }

        Pageable pageable = PageRequest.of(page, size);
        Page<ConnectorResponse> response = connectorService.getAllConnectors(pageable);

        log.debug("Found {} Connectors", response.getNumberOfElements());
        return ResponseEntity.ok(response);
    }

}