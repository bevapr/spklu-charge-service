package com.example.charging.repository.region;

import com.example.charging.model.region.District;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DistrictRepository extends JpaRepository<District, String> {
    boolean existsByDistrictNameAndRegencyId(String districtName, String regencyId);
    boolean existsByDistrictNameAndRegencyIdAndDistrictIdNot(
            String districtName, String regencyId, String districtId);
    boolean existsByRegencyId(String regencyId);
}
