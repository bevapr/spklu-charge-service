package com.example.charging.repository.charging;

import com.example.charging.model.charging.Connector;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConnectorRepository extends JpaRepository<Connector, String> {
    boolean existsByChargeboxId(String chargeboxId);
    long countByChargeboxId(String chargeboxId);
    boolean existsByNamaConnectorIgnoreCaseAndChargeboxId(String namaConnector, String chargeboxId);
    boolean existsByNamaConnectorIgnoreCaseAndChargeboxIdAndIdNot(
            String namaConnector, String chargeboxId, String id);

}
