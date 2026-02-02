package com.example.charging.service.charging;

import com.example.charging.config.BusinessException;
import com.example.charging.dto.charging.DistributorChargeBoxRequest;
import com.example.charging.dto.charging.DistributorChargeBoxResponse;
import com.example.charging.model.charging.DistributorChargeBox;
import com.example.charging.repository.charging.ChargeBoxRepository;
import com.example.charging.repository.charging.DistributorChargeBoxRepository;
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
public class DistributorChargeBoxServiceImpl implements DistributorChargeBoxService {

    private static final String DISTRIBUTOR_NOT_FOUND = "Distributor with id %s not found";
    private static final String DISTRIBUTOR_ALREADY_EXISTS = "Distributor with id %s already exists";
    private static final String DISTRIBUTOR_NAME_EXISTS = "Distributor name '%s' already exists";
    private static final String DISTRIBUTOR_HAS_CHARGEBOXES = "Cannot delete distributor. It has %d associated charge box(es)";

    private final DistributorChargeBoxRepository distributorRepository;
    private final ChargeBoxRepository chargeBoxRepository;

    @Override
    public DistributorChargeBoxResponse createDistributor(DistributorChargeBoxRequest request) {
        log.info("Creating new Distributor: {}", request.getDistributor());

        if (distributorRepository.existsById(request.getId())) {
            throw new BusinessException(
                    String.format(DISTRIBUTOR_ALREADY_EXISTS, request.getId()),
                    "DISTRIBUTOR_ALREADY_EXISTS",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (distributorRepository.existsByDistributorIgnoreCase(request.getDistributor())) {
            throw new BusinessException(
                    String.format(DISTRIBUTOR_NAME_EXISTS, request.getDistributor()),
                    "DISTRIBUTOR_NAME_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        DistributorChargeBox distributor = DistributorChargeBox.builder()
                .id(request.getId())
                .distributor(request.getDistributor())
                .createdAt(LocalDateTime.now())
                .build();

        DistributorChargeBox saved = distributorRepository.save(distributor);
        log.info("Distributor created successfully with id: {}", saved.getId());

        return toResponse(saved);
    }

    @Override
    public DistributorChargeBoxResponse updateDistributor(String id, DistributorChargeBoxRequest request) {
        log.info("Updating Distributor with id: {}", id);

        DistributorChargeBox distributor = distributorRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(DISTRIBUTOR_NOT_FOUND, id),
                        "DISTRIBUTOR_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        if (!request.getDistributor().equals(distributor.getDistributor()) &&
                distributorRepository.existsByDistributorIgnoreCaseAndIdNot(
                        request.getDistributor(), id)) {
            throw new BusinessException(
                    String.format(DISTRIBUTOR_NAME_EXISTS, request.getDistributor()),
                    "DISTRIBUTOR_NAME_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        distributor.setDistributor(request.getDistributor());

        DistributorChargeBox updated = distributorRepository.save(distributor);
        log.info("Distributor with id {} updated successfully", id);

        return toResponse(updated);
    }

    @Override
    public void deleteDistributor(String id) {
        log.warn("Attempting to delete Distributor with id: {}", id);

        if (!distributorRepository.existsById(id)) {
            throw new BusinessException(
                    String.format(DISTRIBUTOR_NOT_FOUND, id),
                    "DISTRIBUTOR_NOT_FOUND",
                    HttpStatus.NOT_FOUND
            );
        }

        long chargeBoxCount = chargeBoxRepository.countByDistributorId(id);
        if (chargeBoxCount > 0) {
            throw new BusinessException(
                    String.format(DISTRIBUTOR_HAS_CHARGEBOXES, chargeBoxCount),
                    "DISTRIBUTOR_HAS_CHARGEBOXES",
                    HttpStatus.BAD_REQUEST
            );
        }

        distributorRepository.deleteById(id);
        log.info("Distributor with id {} deleted successfully", id);
    }

    @Override
    @Transactional(readOnly = true)
    public DistributorChargeBoxResponse getDistributorById(String id) {
        log.debug("Fetching Distributor with id: {}", id);

        DistributorChargeBox distributor = distributorRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(DISTRIBUTOR_NOT_FOUND, id),
                        "DISTRIBUTOR_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        log.debug("Distributor found: {} - {}", distributor.getId(), distributor.getDistributor());
        return toResponse(distributor);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DistributorChargeBoxResponse> getAllDistributors(Pageable pageable) {
        log.debug("Fetching all Distributors - page: {}, size: {}",
                pageable.getPageNumber(), pageable.getPageSize());

        Page<DistributorChargeBoxResponse> result = distributorRepository.findAll(pageable)
                .map(this::toResponse);

        log.debug("Found {} Distributors on page {}",
                result.getNumberOfElements(), pageable.getPageNumber());

        return result;
    }

    private DistributorChargeBoxResponse toResponse(DistributorChargeBox distributor) {
        return DistributorChargeBoxResponse.builder()
                .id(distributor.getId())
                .distributor(distributor.getDistributor())
                .createdAt(distributor.getCreatedAt())
                .build();
    }
}