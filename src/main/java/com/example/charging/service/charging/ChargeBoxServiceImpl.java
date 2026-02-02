package com.example.charging.service.charging;

import com.example.charging.config.BusinessException;
import com.example.charging.dto.charging.ChargeBoxRequest;
import com.example.charging.dto.charging.ChargeBoxResponse;
import com.example.charging.dto.charging.DistributorInfoResponse;
import com.example.charging.dto.charging.SpkluInfoResponse;
import com.example.charging.model.charging.ChargeBox;
import com.example.charging.repository.charging.ChargeBoxRepository;
import com.example.charging.repository.charging.ConnectorRepository;
import com.example.charging.repository.charging.DistributorChargeBoxRepository;
import com.example.charging.repository.charging.SpkluRepository;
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
public class ChargeBoxServiceImpl implements ChargeBoxService {

    private static final String CHARGE_BOX_NOT_FOUND = "ChargeBox with id %s not found";
    private static final String CHARGE_BOX_ALREADY_EXISTS = "ChargeBox with id %s already exists";
    private static final String CHARGE_BOX_NAME_EXISTS = "ChargeBox name '%s' already exists in SPKLU %d";
    private static final String SPKLU_NOT_FOUND = "SPKLU with id %d not found";
    private static final String DISTRIBUTOR_NOT_FOUND = "Distributor with id %s not found";

    private final ChargeBoxRepository chargeboxRepository;
    private final SpkluRepository spkluRepository;
    private final DistributorChargeBoxRepository distributorRepository;
    private final ConnectorRepository connectorRepository;

    @Override
    public ChargeBoxResponse createChargeBox(ChargeBoxRequest request) {
        log.info("Creating new ChargeBox: {} for SPKLU: {}",
                request.getNamaChargebox(), request.getSpkluId());

        if (chargeboxRepository.existsById(request.getId())) {
            throw new BusinessException(
                    String.format(CHARGE_BOX_ALREADY_EXISTS, request.getId()),
                    "CHARGE_BOX_ALREADY_EXISTS",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (!spkluRepository.existsById(request.getSpkluId())) {
            throw new BusinessException(
                    String.format(SPKLU_NOT_FOUND, request.getSpkluId()),
                    "SPKLU_NOT_FOUND",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (request.getDistributorId() != null &&
                !request.getDistributorId().isEmpty() &&
                !distributorRepository.existsById(request.getDistributorId())) {
            throw new BusinessException(
                    String.format(DISTRIBUTOR_NOT_FOUND, request.getDistributorId()),
                    "DISTRIBUTOR_NOT_FOUND",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (chargeboxRepository.existsByNamaChargeboxIgnoreCaseAndSpkluId(
                request.getNamaChargebox(), request.getSpkluId())) {
            throw new BusinessException(
                    String.format(CHARGE_BOX_NAME_EXISTS, request.getNamaChargebox(), request.getSpkluId()),
                    "CHARGE_BOX_NAME_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        ChargeBox chargeBox = ChargeBox.builder()
                .id(request.getId())
                .spkluId(request.getSpkluId())
                .namaChargebox(request.getNamaChargebox())
                .merek(request.getMerek())
                .type(request.getType())
                .dayaChargebox(request.getDayaChargebox())
                .status(request.getStatus())
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .distributorId(request.getDistributorId())
                .createdAt(LocalDateTime.now())
                .build();

        ChargeBox saved = chargeboxRepository.save(chargeBox);
        log.info("ChargeBox created successfully with id: {}", saved.getId());

        return toResponse(saved);
    }

    @Override
    public ChargeBoxResponse updateChargeBox(String id, ChargeBoxRequest request) {
        log.info("Updating ChargeBox with id: {}", id);

        ChargeBox chargeBox = chargeboxRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(CHARGE_BOX_NOT_FOUND, id),
                        "CHARGE_BOX_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        if (!request.getSpkluId().equals(chargeBox.getSpkluId())) {
            if (!spkluRepository.existsById(request.getSpkluId())) {
                throw new BusinessException(
                        String.format(SPKLU_NOT_FOUND, request.getSpkluId()),
                        "SPKLU_NOT_FOUND",
                        HttpStatus.BAD_REQUEST
                );
            }
        }

        if (request.getDistributorId() != null &&
                !request.getDistributorId().equals(chargeBox.getDistributorId()) &&
                !distributorRepository.existsById(request.getDistributorId())) {
            throw new BusinessException(
                    String.format(DISTRIBUTOR_NOT_FOUND, request.getDistributorId()),
                    "DISTRIBUTOR_NOT_FOUND",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (!request.getNamaChargebox().equals(chargeBox.getNamaChargebox()) &&
                chargeboxRepository.existsByNamaChargeboxIgnoreCaseAndSpkluIdAndIdNot(
                        request.getNamaChargebox(),
                        request.getSpkluId(),
                        id)) {
            throw new BusinessException(
                    String.format(CHARGE_BOX_NAME_EXISTS, request.getNamaChargebox(), request.getSpkluId()),
                    "CHARGE_BOX_NAME_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        chargeBox.setNamaChargebox(request.getNamaChargebox());
        chargeBox.setMerek(request.getMerek());
        chargeBox.setType(request.getType());
        chargeBox.setDayaChargebox(request.getDayaChargebox());
        chargeBox.setStatus(request.getStatus());
        chargeBox.setIsActive(request.getIsActive());
        chargeBox.setSpkluId(request.getSpkluId());
        chargeBox.setDistributorId(request.getDistributorId());

        ChargeBox updated = chargeboxRepository.save(chargeBox);
        log.info("ChargeBox with id {} updated successfully", id);

        return toResponse(updated);
    }

    @Override
    public void deleteChargeBox(String id) {
        log.warn("Attempting to delete ChargeBox with id: {}", id);

        if (!chargeboxRepository.existsById(id)) {
            throw new BusinessException(
                    String.format(CHARGE_BOX_NOT_FOUND, id),
                    "CHARGE_BOX_NOT_FOUND",
                    HttpStatus.NOT_FOUND
            );
        }

        if (connectorRepository.existsByChargeboxId(id)) {
            long connectorCount = connectorRepository.countByChargeboxId(id);
            throw new BusinessException(
                    String.format("Cannot delete ChargeBox. It has %d associated connector(s)", connectorCount),
                    "CHARGE_BOX_HAS_CONNECTORS",
                    HttpStatus.BAD_REQUEST
            );
        }

        chargeboxRepository.deleteById(id);
        log.info("ChargeBox with id {} deleted successfully", id);
    }

    @Override
    @Transactional(readOnly = true)
    public ChargeBoxResponse getChargeBoxById(String id) {
        log.debug("Fetching ChargeBox with id: {}", id);

        ChargeBox chargeBox = chargeboxRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(CHARGE_BOX_NOT_FOUND, id),
                        "CHARGE_BOX_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        log.debug("ChargeBox found: {} - {}", chargeBox.getId(), chargeBox.getNamaChargebox());
        return toResponse(chargeBox);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ChargeBoxResponse> getAllChargeBoxes(Pageable pageable) {
        log.debug("Fetching all ChargeBoxes - page: {}, size: {}",
                pageable.getPageNumber(), pageable.getPageSize());

        Page<ChargeBoxResponse> result = chargeboxRepository.findAll(pageable)
                .map(this::toResponse);

        log.debug("Found {} ChargeBoxes on page {}",
                result.getNumberOfElements(), pageable.getPageNumber());

        return result;
    }

    private ChargeBoxResponse toResponse(ChargeBox cb) {
        Long connectorCount = connectorRepository.countByChargeboxId(cb.getId());

        ChargeBoxResponse.ChargeBoxResponseBuilder builder = ChargeBoxResponse.builder()
                .id(cb.getId())
                .spkluId(cb.getSpkluId())
                .namaChargebox(cb.getNamaChargebox())
                .merek(cb.getMerek())
                .type(cb.getType())
                .dayaChargebox(cb.getDayaChargebox())
                .status(cb.getStatus())
                .isActive(cb.getIsActive())
                .connectorCount(connectorCount)
                .distributorId(cb.getDistributorId())
                .createdAt(cb.getCreatedAt());

        if (cb.getSpklu() != null) {
            builder.spkluInfo(SpkluInfoResponse.builder()
                    .id(cb.getSpklu().getId())
                    .namaSpklu(cb.getSpklu().getNamaSpklu())
                    .alamatSpklu(cb.getSpklu().getAlamatSpklu())
                    .provinceId(cb.getSpklu().getProvinceId())
                    .regencyId(cb.getSpklu().getRegencyId())
                    .districtId(cb.getSpklu().getDistrictId())
                    .villageId(cb.getSpklu().getVillageId())
                    .kodepos(cb.getSpklu().getKodepos())
                    .build());
        }

        if (cb.getDistributor() != null) {
            builder.distributorInfo(DistributorInfoResponse.builder()
                    .id(cb.getDistributor().getId())
                    .distributor(cb.getDistributor().getDistributor())
                    .build());
        }

        return builder.build();
    }
}