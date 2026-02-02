package com.example.charging.service.charging;

import com.example.charging.config.BusinessException;
import com.example.charging.dto.charging.ConnectorRequest;
import com.example.charging.dto.charging.ConnectorResponse;
import com.example.charging.model.charging.Connector;
import com.example.charging.repository.charging.ChargeBoxRepository;
import com.example.charging.repository.charging.ConnectorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class ConnectorServiceImpl implements ConnectorService {

    private static final String CONNECTOR_NOT_FOUND = "Connector with id %s not found";
    private static final String CONNECTOR_ALREADY_EXISTS = "Connector with id %s already exists";
    private static final String CONNECTOR_NAME_EXISTS = "Connector name '%s' already exists in ChargeBox %s";
    private static final String CHARGEBOX_NOT_FOUND = "ChargeBox with id %s not found";

    private final ConnectorRepository connectorRepository;
    private final ChargeBoxRepository chargeBoxRepository;

    @Override
    public ConnectorResponse createConnector(ConnectorRequest request) {
        log.info("Creating new Connector: {} for ChargeBox: {}",
                request.getNamaConnector(), request.getChargeboxId());

        if (connectorRepository.existsById(request.getId())) {
            throw new BusinessException(
                    String.format(CONNECTOR_ALREADY_EXISTS, request.getId()),
                    "CONNECTOR_ALREADY_EXISTS",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (!chargeBoxRepository.existsById(request.getChargeboxId())) {
            throw new BusinessException(
                    String.format(CHARGEBOX_NOT_FOUND, request.getChargeboxId()),
                    "CHARGEBOX_NOT_FOUND",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (connectorRepository.existsByNamaConnectorIgnoreCaseAndChargeboxId(
                request.getNamaConnector(), request.getChargeboxId())) {
            throw new BusinessException(
                    String.format(CONNECTOR_NAME_EXISTS, request.getNamaConnector(), request.getChargeboxId()),
                    "CONNECTOR_NAME_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        Connector connector = Connector.builder()
                .id(request.getId())
                .chargeboxId(request.getChargeboxId())
                .namaConnector(request.getNamaConnector())
                .typeConnector(request.getTypeConnector())
                .status(request.getStatus())
                .rpKwh(request.getRpKwh())
                .isQueue(request.getIsQueue() != null ? request.getIsQueue() : false)
                .createdAt(LocalDateTime.now())
                .build();

        Connector saved = connectorRepository.save(connector);
        log.info("Connector created successfully with id: {}", saved.getId());

        return toResponse(saved);
    }

    @Override
    public ConnectorResponse updateConnector(String id, ConnectorRequest request) {
        log.info("Updating Connector with id: {}", id);

        Connector connector = connectorRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(CONNECTOR_NOT_FOUND, id),
                        "CONNECTOR_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        if (!request.getChargeboxId().equals(connector.getChargeboxId())) {
            if (!chargeBoxRepository.existsById(request.getChargeboxId())) {
                throw new BusinessException(
                        String.format(CHARGEBOX_NOT_FOUND, request.getChargeboxId()),
                        "CHARGEBOX_NOT_FOUND",
                        HttpStatus.BAD_REQUEST
                );
            }
        }

        if (!request.getNamaConnector().equals(connector.getNamaConnector()) &&
                connectorRepository.existsByNamaConnectorIgnoreCaseAndChargeboxIdAndIdNot(
                        request.getNamaConnector(),
                        request.getChargeboxId(),
                        id)) {
            throw new BusinessException(
                    String.format(CONNECTOR_NAME_EXISTS, request.getNamaConnector(), request.getChargeboxId()),
                    "CONNECTOR_NAME_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        connector.setNamaConnector(request.getNamaConnector());
        connector.setTypeConnector(request.getTypeConnector());
        connector.setStatus(request.getStatus());
        connector.setRpKwh(request.getRpKwh());
        connector.setIsQueue(request.getIsQueue());
        connector.setChargeboxId(request.getChargeboxId());

        Connector updated = connectorRepository.save(connector);
        log.info("Connector with id {} updated successfully", id);

        return toResponse(updated);
    }

    @Override
    public void deleteConnector(String id) {
        log.warn("Attempting to delete Connector with id: {}", id);

        if (!connectorRepository.existsById(id)) {
            throw new BusinessException(
                    String.format(CONNECTOR_NOT_FOUND, id),
                    "CONNECTOR_NOT_FOUND",
                    HttpStatus.NOT_FOUND
            );
        }

        connectorRepository.deleteById(id);
        log.info("Connector with id {} deleted successfully", id);
    }

    @Override
    @Transactional(readOnly = true)
    public ConnectorResponse getConnectorById(String id) {
        log.debug("Fetching Connector with id: {}", id);

        Connector connector = connectorRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(CONNECTOR_NOT_FOUND, id),
                        "CONNECTOR_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        log.debug("Connector found: {} - {}", connector.getId(), connector.getNamaConnector());
        return toResponse(connector);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ConnectorResponse> getAllConnectors(Pageable pageable) {
        log.debug("Fetching all Connectors - page: {}, size: {}",
                pageable.getPageNumber(), pageable.getPageSize());

        Page<ConnectorResponse> result = connectorRepository.findAll(pageable)
                .map(this::toResponse);

        log.debug("Found {} Connectors on page {}",
                result.getNumberOfElements(), pageable.getPageNumber());

        return result;
    }

    private ConnectorResponse toResponse(Connector connector) {
        return ConnectorResponse.builder()
                .id(connector.getId())
                .chargeboxId(connector.getChargeboxId())
                .namaConnector(connector.getNamaConnector())
                .typeConnector(connector.getTypeConnector())
                .status(connector.getStatus())
                .rpKwh(connector.getRpKwh())
                .isQueue(connector.getIsQueue())
                .createdAt(connector.getCreatedAt())
                .build();
    }
}