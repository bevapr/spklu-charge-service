package com.example.charging.service.region;

import com.example.charging.config.BusinessException;
import com.example.charging.dto.region.PostalCodeRequest;
import com.example.charging.dto.region.PostalCodeResponse;
import com.example.charging.model.region.PostalCode;
import com.example.charging.repository.region.DistrictRepository;
import com.example.charging.repository.region.PostalCodeRepository;
import com.example.charging.repository.region.ProvinceRepository;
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
public class PostalCodeServiceImpl implements PostalCodeService {

    private static final String POSTAL_CODE_NOT_FOUND = "Postal code with id %s not found";
    private static final String POSTAL_CODE_ALREADY_EXISTS = "Postal code with id %s already exists";
    private static final String POSTAL_CODE_DUPLICATE = "Postal code '%s' already exists";
    private static final String PROVINCE_NOT_FOUND = "Province with id %s not found";
    private static final String REGENCY_NOT_FOUND = "Regency with id %s not found";
    private static final String DISTRICT_NOT_FOUND = "District with id %s not found";
    private static final String VILLAGE_NOT_FOUND = "Village with id %s not found";

    private final PostalCodeRepository postalCodeRepository;
    private final ProvinceRepository provinceRepository;
    private final RegencyRepository regencyRepository;
    private final DistrictRepository districtRepository;
    private final VillageRepository villageRepository;

    @Override
    public PostalCodeResponse createPostalCode(PostalCodeRequest request) {
        log.info("Creating new postal code: {} for village: {}",
                request.getKodepos(), request.getVillageId());

        if (postalCodeRepository.existsById(request.getId())) {
            throw new BusinessException(
                    String.format(POSTAL_CODE_ALREADY_EXISTS, request.getId()),
                    "POSTAL_CODE_ALREADY_EXISTS",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (postalCodeRepository.existsByKodepos(request.getKodepos())) {
            throw new BusinessException(
                    String.format(POSTAL_CODE_DUPLICATE, request.getKodepos()),
                    "POSTAL_CODE_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        validateHierarchy(request);

        PostalCode postalCode = PostalCode.builder()
                .id(request.getId())
                .provinceId(request.getProvinceId())
                .regencyId(request.getRegencyId())
                .districtId(request.getDistrictId())
                .villageId(request.getVillageId())
                .kodepos(request.getKodepos())
                .createdAt(LocalDateTime.now())
                .build();

        PostalCode saved = postalCodeRepository.save(postalCode);
        log.info("Postal code created successfully with id: {}", saved.getId());

        return toResponse(saved);
    }

    @Override
    public PostalCodeResponse updatePostalCode(String id, PostalCodeRequest request) {
        log.info("Updating postal code with id: {}", id);

        PostalCode postalCode = postalCodeRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(POSTAL_CODE_NOT_FOUND, id),
                        "POSTAL_CODE_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        if (!request.getKodepos().equals(postalCode.getKodepos()) &&
                postalCodeRepository.existsByKodepos(request.getKodepos())) {
            throw new BusinessException(
                    String.format(POSTAL_CODE_DUPLICATE, request.getKodepos()),
                    "POSTAL_CODE_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        validateHierarchy(request);

        postalCode.setProvinceId(request.getProvinceId());
        postalCode.setRegencyId(request.getRegencyId());
        postalCode.setDistrictId(request.getDistrictId());
        postalCode.setVillageId(request.getVillageId());
        postalCode.setKodepos(request.getKodepos());

        PostalCode updated = postalCodeRepository.save(postalCode);
        log.info("Postal code with id {} updated successfully", id);

        return toResponse(updated);
    }

    @Override
    public void deletePostalCode(String id) {
        log.warn("Attempting to delete postal code with id: {}", id);

        if (!postalCodeRepository.existsById(id)) {
            throw new BusinessException(
                    String.format(POSTAL_CODE_NOT_FOUND, id),
                    "POSTAL_CODE_NOT_FOUND",
                    HttpStatus.NOT_FOUND
            );
        }

        postalCodeRepository.deleteById(id);
        log.info("Postal code with id {} deleted successfully", id);
    }

    @Override
    @Transactional(readOnly = true)
    public PostalCodeResponse getPostalCodeById(String id) {
        log.debug("Fetching postal code with id: {}", id);

        PostalCode postalCode = postalCodeRepository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(POSTAL_CODE_NOT_FOUND, id),
                        "POSTAL_CODE_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        log.debug("Postal code found: {} - {}", postalCode.getId(), postalCode.getKodepos());
        return toResponse(postalCode);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PostalCodeResponse> getAllPostalCodes(Pageable pageable) {
        log.debug("Fetching all postal codes - page: {}, size: {}",
                pageable.getPageNumber(), pageable.getPageSize());

        Page<PostalCodeResponse> result = postalCodeRepository.findAll(pageable)
                .map(this::toResponse);

        log.debug("Found {} postal codes on page {}",
                result.getNumberOfElements(), pageable.getPageNumber());

        return result;
    }

    private void validateHierarchy(PostalCodeRequest request) {
        if (!provinceRepository.existsById(request.getProvinceId())) {
            throw new BusinessException(
                    String.format(PROVINCE_NOT_FOUND, request.getProvinceId()),
                    "PROVINCE_NOT_FOUND",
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

        if (!districtRepository.existsById(request.getDistrictId())) {
            throw new BusinessException(
                    String.format(DISTRICT_NOT_FOUND, request.getDistrictId()),
                    "DISTRICT_NOT_FOUND",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (!villageRepository.existsById(request.getVillageId())) {
            throw new BusinessException(
                    String.format(VILLAGE_NOT_FOUND, request.getVillageId()),
                    "VILLAGE_NOT_FOUND",
                    HttpStatus.BAD_REQUEST
            );
        }
    }

    private PostalCodeResponse toResponse(PostalCode postalCode) {
        return PostalCodeResponse.builder()
                .id(postalCode.getId())
                .provinceId(postalCode.getProvinceId())
                .regencyId(postalCode.getRegencyId())
                .districtId(postalCode.getDistrictId())
                .villageId(postalCode.getVillageId())
                .kodepos(postalCode.getKodepos())
                .createdAt(postalCode.getCreatedAt())
                .build();
    }
}