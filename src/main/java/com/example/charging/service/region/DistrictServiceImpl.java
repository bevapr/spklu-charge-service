package com.example.charging.service.region;

import com.example.charging.config.BusinessException;
import com.example.charging.dto.region.DistrictRequest;
import com.example.charging.dto.region.DistrictResponse;
import com.example.charging.model.region.District;
import com.example.charging.repository.region.DistrictRepository;
import com.example.charging.repository.region.RegencyRepository;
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
public class DistrictServiceImpl implements DistrictService {

    private static final String DISTRICT_NOT_FOUND = "District with id %s not found";
    private static final String DISTRICT_ALREADY_EXISTS = "District with id %s already exists";
    private static final String DISTRICT_NAME_EXISTS = "District name '%s' already exists in regency %s";
    private static final String REGENCY_NOT_FOUND = "Regency with id %s not found";

    private final DistrictRepository districtRepository;
    private final RegencyRepository regencyRepository;
    private final VillageRepository villageRepository;

    @Override
    public DistrictResponse createDistrict(DistrictRequest request) {
        log.info("Creating new district: {}", request.getDistrictName());

        if (districtRepository.existsById(request.getDistrictId())) {
            throw new BusinessException(
                    String.format(DISTRICT_ALREADY_EXISTS, request.getDistrictId()),
                    "DISTRICT_ALREADY_EXISTS",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (!regencyRepository.existsById(request.getRegencyId())) {
            throw new BusinessException(
                    String.format(REGENCY_NOT_FOUND, request.getRegencyId()),
                    "REGENCY_NOT_FOUND",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (districtRepository.existsByDistrictNameAndRegencyId(
                request.getDistrictName(), request.getRegencyId())) {
            throw new BusinessException(
                    String.format(DISTRICT_NAME_EXISTS, request.getDistrictName(), request.getRegencyId()),
                    "DISTRICT_NAME_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        District district = District.builder()
                .districtId(request.getDistrictId())
                .districtName(request.getDistrictName())
                .regencyId(request.getRegencyId())
                .createdAt(LocalDateTime.now())
                .build();

        District saved = districtRepository.save(district);
        log.info("District created successfully with id: {}", saved.getDistrictId());

        return toResponse(saved);
    }

    @Override
    public DistrictResponse updateDistrict(String id, DistrictRequest request) {
        log.info("Updating district with id: {}", id);

        District district = districtRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(DISTRICT_NOT_FOUND, id),
                        "DISTRICT_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        if (!request.getRegencyId().equals(district.getRegencyId())) {
            if (!regencyRepository.existsById(request.getRegencyId())) {
                throw new BusinessException(
                        String.format(REGENCY_NOT_FOUND, request.getRegencyId()),
                        "REGENCY_NOT_FOUND",
                        HttpStatus.BAD_REQUEST
                );
            }
        }

        if (!request.getDistrictName().equals(district.getDistrictName()) &&
                districtRepository.existsByDistrictNameAndRegencyIdAndDistrictIdNot(
                        request.getDistrictName(),
                        request.getRegencyId(),
                        id)) {
            throw new BusinessException(
                    String.format(DISTRICT_NAME_EXISTS, request.getDistrictName(), request.getRegencyId()),
                    "DISTRICT_NAME_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        district.setDistrictName(request.getDistrictName());
        district.setRegencyId(request.getRegencyId());

        District updated = districtRepository.save(district);
        log.info("District with id {} updated successfully", id);

        return toResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public DistrictResponse getDistrictById(String id) {
        log.debug("Fetching district with id: {}", id);

        District district = districtRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(DISTRICT_NOT_FOUND, id),
                        "DISTRICT_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        log.debug("District found: {}", district.getDistrictName());
        return toResponse(district);
    }

    @Override
    public void deleteDistrict(String id) {
        log.warn("Attempting to delete district with id: {}", id);

        if (!districtRepository.existsById(id)) {
            throw new BusinessException(
                    String.format(DISTRICT_NOT_FOUND, id),
                    "DISTRICT_NOT_FOUND",
                    HttpStatus.NOT_FOUND
            );
        }

         if (villageRepository.existsByDistrictId(id)) {
             throw new BusinessException(
                 "Cannot delete district because it has associated villages",
                 "DISTRICT_HAS_RELATIONS",
                 HttpStatus.BAD_REQUEST
             );
         }

        districtRepository.deleteById(id);
        log.info("District with id {} deleted successfully", id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DistrictResponse> getAllDistricts(Pageable pageable) {
        log.debug("Fetching all districts - page: {}, size: {}",
                pageable.getPageNumber(), pageable.getPageSize());

        Page<DistrictResponse> result = districtRepository.findAll(pageable)
                .map(this::toResponse);

        log.debug("Found {} districts on page {}",
                result.getNumberOfElements(), pageable.getPageNumber());

        return result;
    }

    private DistrictResponse toResponse(District district) {
        return DistrictResponse.builder()
                .districtId(district.getDistrictId())
                .districtName(district.getDistrictName())
                .regencyId(district.getRegencyId())
                .createdAt(district.getCreatedAt())
                .build();
    }
}
