package com.example.charging.service.region;

import com.example.charging.config.BusinessException;
import com.example.charging.dto.region.VillageRequest;
import com.example.charging.dto.region.VillageResponse;
import com.example.charging.model.region.Village;
import com.example.charging.repository.region.DistrictRepository;
import com.example.charging.repository.region.VillageRepository;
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
public class VillageServiceImpl implements VillageService {

    private static final String VILLAGE_NOT_FOUND = "Village with id %s not found";
    private static final String VILLAGE_ALREADY_EXISTS = "Village with id %s already exists";
    private static final String VILLAGE_NAME_EXISTS = "Village name '%s' already exists in district %s";
    private static final String DISTRICT_NOT_FOUND = "District with id %s not found";

    private final VillageRepository villageRepository;
    private final DistrictRepository districtRepository;

    @Override
    public VillageResponse createVillage(VillageRequest request) {
        log.info("Creating new village: {} for district: {}",
                request.getVillageName(), request.getDistrictId());

        if (villageRepository.existsById(request.getVillageId())) {
            throw new BusinessException(
                    String.format(VILLAGE_ALREADY_EXISTS, request.getVillageId()),
                    "VILLAGE_ALREADY_EXISTS",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (!districtRepository.existsById(request.getDistrictId())) {
            throw new BusinessException(
                    String.format(DISTRICT_NOT_FOUND, request.getDistrictId()),
                    "DISTRICT_NOT_FOUND",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (villageRepository.existsByVillageNameIgnoreCaseAndDistrictId(
                request.getVillageName(), request.getDistrictId())) {
            throw new BusinessException(
                    String.format(VILLAGE_NAME_EXISTS, request.getVillageName(), request.getDistrictId()),
                    "VILLAGE_NAME_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        Village village = Village.builder()
                .villageId(request.getVillageId())
                .villageName(request.getVillageName())
                .districtId(request.getDistrictId())
                .createdAt(LocalDateTime.now())
                .build();

        Village saved = villageRepository.save(village);
        log.info("Village created successfully with id: {}", saved.getVillageId());

        return toResponse(saved);
    }

    @Override
    public VillageResponse updateVillage(String id, VillageRequest request) {
        log.info("Updating village with id: {}", id);

        Village village = villageRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(VILLAGE_NOT_FOUND, id),
                        "VILLAGE_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        if (!request.getDistrictId().equals(village.getDistrictId())) {
            if (!districtRepository.existsById(request.getDistrictId())) {
                throw new BusinessException(
                        String.format(DISTRICT_NOT_FOUND, request.getDistrictId()),
                        "DISTRICT_NOT_FOUND",
                        HttpStatus.BAD_REQUEST
                );
            }
        }

        if (!request.getVillageName().equals(village.getVillageName()) &&
                villageRepository.existsByVillageNameIgnoreCaseAndDistrictIdAndVillageIdNot(
                        request.getVillageName(),
                        request.getDistrictId(),
                        id)) {
            throw new BusinessException(
                    String.format(VILLAGE_NAME_EXISTS, request.getVillageName(), request.getDistrictId()),
                    "VILLAGE_NAME_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        village.setVillageName(request.getVillageName());
        village.setDistrictId(request.getDistrictId());

        Village updated = villageRepository.save(village);
        log.info("Village with id {} updated successfully", id);

        return toResponse(updated);
    }

    @Override
    public void deleteVillage(String id) {
        log.warn("Attempting to delete village with id: {}", id);

        Village village = villageRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(VILLAGE_NOT_FOUND, id),
                        "VILLAGE_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        villageRepository.delete(village);
        log.info("Village with id {} deleted successfully", id);
    }

    @Override
    @Transactional(readOnly = true)
    public VillageResponse getVillageById(String id) {
        log.debug("Fetching village with id: {}", id);

        Village village = villageRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(VILLAGE_NOT_FOUND, id),
                        "VILLAGE_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        log.debug("Village found: {} - {}", village.getVillageId(), village.getVillageName());
        return toResponse(village);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<VillageResponse> getAllVillages(Pageable pageable) {
        log.debug("Fetching all villages - page: {}, size: {}",
                pageable.getPageNumber(), pageable.getPageSize());

        Page<VillageResponse> result = villageRepository.findAll(pageable)
                .map(this::toResponse);

        log.debug("Found {} villages on page {}",
                result.getNumberOfElements(), pageable.getPageNumber());

        return result;
    }

    private VillageResponse toResponse(Village village) {
        return VillageResponse.builder()
                .villageId(village.getVillageId())
                .villageName(village.getVillageName())
                .districtId(village.getDistrictId())
                .createdAt(village.getCreatedAt())
                .build();
    }
}