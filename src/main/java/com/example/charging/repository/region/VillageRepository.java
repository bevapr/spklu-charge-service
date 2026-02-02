package com.example.charging.repository.region;

import com.example.charging.model.region.Village;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VillageRepository extends JpaRepository<Village, String> {
    boolean existsByDistrictId(String districtId);
    boolean existsByVillageNameIgnoreCaseAndDistrictId(String villageName, String districtId);
    boolean existsByVillageNameIgnoreCaseAndDistrictIdAndVillageIdNot(
            String villageName, String districtId, String villageId);
}
