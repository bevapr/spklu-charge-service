package com.example.charging.service.charging;

import com.example.charging.config.BusinessException;
import com.example.charging.dto.charging.SpkluRequest;
import com.example.charging.dto.charging.SpkluResponse;
import com.example.charging.model.charging.Spklu;
import com.example.charging.repository.charging.ChargeBoxRepository;
import com.example.charging.repository.charging.SpkluRepository;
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
public class SpkluServiceImpl implements SpkluService {

    private static final String SPKLU_NOT_FOUND = "SPKLU with id %d not found";
    private static final String SPKLU_NAME_EXISTS = "SPKLU name '%s' already exists";
    private static final String PROVINCE_NOT_FOUND = "Province with id %s not found";
    private static final String REGENCY_NOT_FOUND = "Regency with id %s not found";
    private static final String DISTRICT_NOT_FOUND = "District with id %s not found";
    private static final String VILLAGE_NOT_FOUND = "Village with id %s not found";
    private static final String POSTAL_CODE_NOT_FOUND = "Postal code %s not found";

    private final SpkluRepository repository;
    private final ProvinceRepository provinceRepository;
    private final RegencyRepository regencyRepository;
    private final DistrictRepository districtRepository;
    private final VillageRepository villageRepository;
    private final PostalCodeRepository postalCodeRepository;
    private final ChargeBoxRepository chargeBoxRepository;

    @Override
    public SpkluResponse createSpklu(SpkluRequest request) {
        log.info("Creating new SPKLU: {}", request.getNamaSpklu());

        if (repository.existsByNamaSpkluIgnoreCase(request.getNamaSpklu())) {
            throw new BusinessException(
                    String.format(SPKLU_NAME_EXISTS, request.getNamaSpklu()),
                    "SPKLU_NAME_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        validateReferences(request);

        Spklu spklu = Spklu.builder()
                .namaSpklu(request.getNamaSpklu())
                .alamatSpklu(request.getAlamatSpklu())
                .provinceId(request.getProvinceId())
                .regencyId(request.getRegencyId())
                .districtId(request.getDistrictId())
                .villageId(request.getVillageId())
                .kodepos(request.getKodepos())
                .createdAt(LocalDateTime.now())
                .build();

        Spklu saved = repository.save(spklu);
        log.info("SPKLU created successfully with id: {}", saved.getId());

        return toResponse(saved);
    }

    @Override
    public SpkluResponse updateSpklu(Long id, SpkluRequest request) {
        log.info("Updating SPKLU with id: {}", id);

        Spklu spklu = repository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(SPKLU_NOT_FOUND, id),
                        "SPKLU_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        if (!request.getNamaSpklu().equals(spklu.getNamaSpklu()) &&
                repository.existsByNamaSpkluIgnoreCaseAndIdNot(request.getNamaSpklu(), id)) {
            throw new BusinessException(
                    String.format(SPKLU_NAME_EXISTS, request.getNamaSpklu()),
                    "SPKLU_NAME_DUPLICATE",
                    HttpStatus.BAD_REQUEST
            );
        }

        validateReferences(request);

        spklu.setNamaSpklu(request.getNamaSpklu());
        spklu.setAlamatSpklu(request.getAlamatSpklu());
        spklu.setProvinceId(request.getProvinceId());
        spklu.setRegencyId(request.getRegencyId());
        spklu.setDistrictId(request.getDistrictId());
        spklu.setVillageId(request.getVillageId());
        spklu.setKodepos(request.getKodepos());

        Spklu updated = repository.save(spklu);
        log.info("SPKLU with id {} updated successfully", id);

        return toResponse(updated);
    }

    @Override
    public void deleteSpklu(Long id) {
        log.warn("Attempting to delete SPKLU with id: {}", id);

        if (!repository.existsById(id)) {
            throw new BusinessException(
                    String.format(SPKLU_NOT_FOUND, id),
                    "SPKLU_NOT_FOUND",
                    HttpStatus.NOT_FOUND
            );
        }

        if (chargeBoxRepository.existsBySpkluId(id)) {
            throw new BusinessException(
                    "Cannot delete SPKLU because it has associated charge boxes",
                    "SPKLU_HAS_CHARGE_BOXES",
                    HttpStatus.BAD_REQUEST
            );
        }
        repository.deleteById(id);
        log.info("SPKLU with id {} deleted successfully", id);
    }

    @Override
    @Transactional(readOnly = true)
    public SpkluResponse getSpkluById(Long id) {
        log.debug("Fetching SPKLU with id: {}", id);

        Spklu spklu = repository.findById(id)
                .orElseThrow(() -> new BusinessException(
                        String.format(SPKLU_NOT_FOUND, id),
                        "SPKLU_NOT_FOUND",
                        HttpStatus.NOT_FOUND
                ));

        log.debug("SPKLU found: {} - {}", spklu.getId(), spklu.getNamaSpklu());
        return toResponse(spklu);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SpkluResponse> getAllSpklu(Pageable pageable) {
        log.debug("Fetching all SPKLU - page: {}, size: {}",
                pageable.getPageNumber(), pageable.getPageSize());

        Page<SpkluResponse> result = repository.findAll(pageable)
                .map(this::toResponse);

        log.debug("Found {} SPKLU on page {}",
                result.getNumberOfElements(), pageable.getPageNumber());

        return result;
    }

    private void validateReferences(SpkluRequest request) {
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

        if (request.getKodepos() != null && !request.getKodepos().isEmpty()) {
            if (!postalCodeRepository.existsByKodepos(request.getKodepos())) {
                throw new BusinessException(
                        String.format(POSTAL_CODE_NOT_FOUND, request.getKodepos()),
                        "POSTAL_CODE_NOT_FOUND",
                        HttpStatus.BAD_REQUEST
                );
            }
        }
    }

    private SpkluResponse toResponse(Spklu spklu) {
        Long chargeBoxCount = chargeBoxRepository.countBySpkluId(spklu.getId());
        return SpkluResponse.builder()
                .id(spklu.getId())
                .namaSpklu(spklu.getNamaSpklu())
                .alamatSpklu(spklu.getAlamatSpklu())
                .provinceId(spklu.getProvinceId())
                .regencyId(spklu.getRegencyId())
                .districtId(spklu.getDistrictId())
                .villageId(spklu.getVillageId())
                .kodepos(spklu.getKodepos())
                .chargeBoxCount(chargeBoxCount)
                .createdAt(spklu.getCreatedAt())
                .build();
    }
}