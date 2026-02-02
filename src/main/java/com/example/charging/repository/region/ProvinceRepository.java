package com.example.charging.repository.region;

import com.example.charging.model.region.Province;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProvinceRepository extends JpaRepository<Province, String> {
    boolean existsByProvinceNameIgnoreCase(String provinceName);
    boolean existsByProvinceNameIgnoreCaseAndProvinceIdNot(String provinceName, String provinceId);
}