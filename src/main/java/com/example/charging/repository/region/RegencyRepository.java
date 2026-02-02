package com.example.charging.repository.region;

import com.example.charging.model.region.Regency;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RegencyRepository extends JpaRepository<Regency, String> {
    boolean existsByProvinceId(String provinceId);
    boolean existsByRegencyNameIgnoreCaseAndProvinceId(String regencyName, String provinceId);
    boolean existsByRegencyNameIgnoreCaseAndProvinceIdAndRegencyIdNot(
            String regencyName, String provinceId, String regencyId);
}
