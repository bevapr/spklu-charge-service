package com.example.charging.repository.charging;

import com.example.charging.model.charging.ChargeBox;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChargeBoxRepository extends JpaRepository<ChargeBox, String> {
    boolean existsBySpkluId(Long spkluId);
    boolean existsByNamaChargeboxIgnoreCaseAndSpkluId(String namaChargebox, Long spkluId);
    boolean existsByNamaChargeboxIgnoreCaseAndSpkluIdAndIdNot(
            String namaChargebox, Long spkluId, String id);
    long countByDistributorId(String distributorId);
    Long countBySpkluId(Long spkluId);
}
