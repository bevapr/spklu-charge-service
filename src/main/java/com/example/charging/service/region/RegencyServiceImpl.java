package com.example.charging.service.region;

import com.example.charging.config.BusinessException;
import com.example.charging.dto.region.RegencyRequest;
import com.example.charging.dto.region.RegencyResponse;
import com.example.charging.model.region.Regency;
import com.example.charging.repository.region.DistrictRepository;
import com.example.charging.repository.region.ProvinceRepository;
import com.example.charging.repository.region.RegencyRepository;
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
public class RegencyServiceImpl implements RegencyService {

    private static final String REGENCY_NOT_FOUND = "Regency with id %s not found";
    private static final String REGENCY_ALREADY_EXISTS = "Regency with id %s already exists";
    private static final String REGENCY_NAME_EXISTS = "Regency name '%s' already exists in province %s";
    private static final String PROVINCE_NOT_FOUND = "Province with id %s not found";

    private final RegencyRepository regencyRepository;
    private final ProvinceRepository provinceRepository;
    private final DistrictRepository districtRepository;

    @Override
    public RegencyResponse createRegency(RegencyRequest request) {
        log.info("Creating new regency: {} for province: {}",
                request.getRegencyName(), request.getProvinceId());

        if (regencyRepository.existsById(request.getRegencyId())) {
            throw new BusinessException(
                    String.format(REGENCY_ALREADY_EXISTS, request.getRegencyId()),
                    "REGENCY_ALREADY_EXISTS",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (!provinceRepository.existsById(request.getProvinceId())) {
            throw new BusinessException(
                    String.format(PROVINCE_NOT_FOUND, request.getProvinceId()),
                    "PROVINCE_NOT_FOUND",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (regencyRepository.existsByRegencyNameIgnoreCaseAndProvinceId(
                request.getRegencyName(), request.getProvinceId())) {
            throw new BusinessException(
                    String.format(REGENCY_NAME_EXISTS, request.getRegencyName(), request.getProvinceId()),
                    "REGENCY_NAME_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        Regency regency = Regency.builder()
                .regencyId(request.getRegencyId())
                .regencyName(request.getRegencyName())
                .provinceId(request.getProvinceId())
                .createdAt(LocalDateTime.now())
                .build();

        Regency saved = regencyRepository.save(regency);
        log.info("Regency created successfully with id: {}", saved.getRegencyId());

        return toResponse(saved);
    }

    @Override
    public RegencyResponse updateRegency(String id, RegencyRequest request) {
        log.info("Updating regency with id: {}", id);

        Regency regency = regencyRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(REGENCY_NOT_FOUND, id),
                        "REGENCY_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        if (!request.getProvinceId().equals(regency.getProvinceId())) {
            if (!provinceRepository.existsById(request.getProvinceId())) {
                throw new BusinessException(
                        String.format(PROVINCE_NOT_FOUND, request.getProvinceId()),
                        "PROVINCE_NOT_FOUND",
                        HttpStatus.BAD_REQUEST
                );
            }
        }

        if (!request.getRegencyName().equals(regency.getRegencyName()) &&
                regencyRepository.existsByRegencyNameIgnoreCaseAndProvinceIdAndRegencyIdNot(
                        request.getRegencyName(),
                        request.getProvinceId(),
                        id)) {
            throw new BusinessException(
                    String.format(REGENCY_NAME_EXISTS, request.getRegencyName(), request.getProvinceId()),
                    "REGENCY_NAME_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        regency.setRegencyName(request.getRegencyName());
        regency.setProvinceId(request.getProvinceId());

        Regency updated = regencyRepository.save(regency);
        log.info("Regency with id {} updated successfully", id);

        return toResponse(updated);
    }

    @Override
    public void deleteRegency(String id) {
        log.warn("Attempting to delete regency with id: {}", id);

        Regency regency = regencyRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(REGENCY_NOT_FOUND, id),
                        "REGENCY_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        if (districtRepository.existsByRegencyId(id)) {
            throw new BusinessException(
                    "Cannot delete regency because it has associated districts",
                    "REGENCY_HAS_DISTRICTS",
                    HttpStatus.BAD_REQUEST
            );
        }

        regencyRepository.delete(regency);
        log.info("Regency with id {} deleted successfully", id);
    }

    @Override
    @Transactional(readOnly = true)
    public RegencyResponse getRegencyById(String id) {
        log.debug("Fetching regency with id: {}", id);

        Regency regency = regencyRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(REGENCY_NOT_FOUND, id),
                        "REGENCY_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        log.debug("Regency found: {} - {}", regency.getRegencyId(), regency.getRegencyName());
        return toResponse(regency);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RegencyResponse> getAllRegencies(Pageable pageable) {
        log.debug("Fetching all regencies - page: {}, size: {}",
                pageable.getPageNumber(), pageable.getPageSize());

        Page<RegencyResponse> result = regencyRepository.findAll(pageable)
                .map(this::toResponse);

        log.debug("Found {} regencies on page {}",
                result.getNumberOfElements(), pageable.getPageNumber());

        return result;
    }

    private RegencyResponse toResponse(Regency regency) {
        return RegencyResponse.builder()
                .regencyId(regency.getRegencyId())
                .regencyName(regency.getRegencyName())
                .provinceId(regency.getProvinceId())
                .createdAt(regency.getCreatedAt())
                .build();
    }
}