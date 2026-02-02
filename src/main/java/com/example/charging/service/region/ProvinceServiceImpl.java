package com.example.charging.service.region;

import com.example.charging.config.BusinessException;
import com.example.charging.dto.region.ProvinceRequest;
import com.example.charging.dto.region.ProvinceResponse;
import com.example.charging.model.region.Province;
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
public class ProvinceServiceImpl implements ProvinceService {

    private static final String PROVINCE_NOT_FOUND = "Province with id %s not found";
    private static final String PROVINCE_ALREADY_EXISTS = "Province with id %s already exists";
    private static final String PROVINCE_NAME_EXISTS = "Province name '%s' already exists";

    private final ProvinceRepository provinceRepository;
    private final RegencyRepository regencyRepository;

    @Override
    public ProvinceResponse createProvince(ProvinceRequest request) {
        log.info("Creating new province: {}", request.getProvinceName());

        if (provinceRepository.existsById(request.getProvinceId())) {
            throw new BusinessException(
                    String.format(PROVINCE_ALREADY_EXISTS, request.getProvinceId()),
                    "PROVINCE_ALREADY_EXISTS",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (provinceRepository.existsByProvinceNameIgnoreCase(request.getProvinceName())) {
            throw new BusinessException(
                    String.format(PROVINCE_NAME_EXISTS, request.getProvinceName()),
                    "PROVINCE_NAME_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        Province province = Province.builder()
                .provinceId(request.getProvinceId())
                .provinceName(request.getProvinceName())
                .createdAt(LocalDateTime.now())
                .build();

        Province saved = provinceRepository.save(province);
        log.info("Province created successfully with id: {}", saved.getProvinceId());

        return toResponse(saved);
    }

    @Override
    public ProvinceResponse updateProvince(String id, ProvinceRequest request) {
        log.info("Updating province with id: {}", id);

        Province province = provinceRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(PROVINCE_NOT_FOUND, id),
                        "PROVINCE_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        if (!request.getProvinceName().equals(province.getProvinceName()) &&
                provinceRepository.existsByProvinceNameIgnoreCaseAndProvinceIdNot(
                        request.getProvinceName(), id)) {
            throw new BusinessException(
                    String.format(PROVINCE_NAME_EXISTS, request.getProvinceName()),
                    "PROVINCE_NAME_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        province.setProvinceName(request.getProvinceName());

        Province updated = provinceRepository.save(province);
        log.info("Province with id {} updated successfully", id);

        return toResponse(updated);
    }

    @Override
    public void deleteProvince(String id) {
        log.warn("Attempting to delete province with id: {}", id);

        Province province = provinceRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(PROVINCE_NOT_FOUND, id),
                        "PROVINCE_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        if (regencyRepository.existsByProvinceId(id)) {
            throw new BusinessException(
                    "Cannot delete province because it has associated regencies",
                    "PROVINCE_HAS_REGENCIES",
                    HttpStatus.BAD_REQUEST
            );
        }

        provinceRepository.delete(province);
        log.info("Province with id {} deleted successfully", id);
    }

    @Override
    @Transactional(readOnly = true)
    public ProvinceResponse getProvinceById(String id) {
        log.debug("Fetching province with id: {}", id);

        Province province = provinceRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(PROVINCE_NOT_FOUND, id),
                        "PROVINCE_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        log.debug("Province found: {}", province.getProvinceName());
        return toResponse(province);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProvinceResponse> getAllProvinces(Pageable pageable) {
        log.debug("Fetching all provinces - page: {}, size: {}",
                pageable.getPageNumber(), pageable.getPageSize());

        Page<ProvinceResponse> result = provinceRepository.findAll(pageable)
                .map(this::toResponse);

        log.debug("Found {} provinces on page {}",
                result.getNumberOfElements(), pageable.getPageNumber());

        return result;
    }

    private ProvinceResponse toResponse(Province province) {
        return ProvinceResponse.builder()
                .provinceId(province.getProvinceId())
                .provinceName(province.getProvinceName())
                .createdAt(province.getCreatedAt())
                .build();
    }
}