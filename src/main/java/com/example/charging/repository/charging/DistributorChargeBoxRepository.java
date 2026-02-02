package com.example.charging.repository.charging;

import com.example.charging.model.charging.DistributorChargeBox;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DistributorChargeBoxRepository extends JpaRepository<DistributorChargeBox, String> {
    boolean existsByDistributorIgnoreCase(String distributor);
    boolean existsByDistributorIgnoreCaseAndIdNot(String distributor, String id);
    boolean existsById(String id);
}
