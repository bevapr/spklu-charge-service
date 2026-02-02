package com.example.charging.dto.charging;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ConnectorRequest {
    @NotBlank(message = "Connector ID is required")
    private String id;

    @NotBlank(message = "ChargeBox ID is required")
    private String chargeboxId;

    @NotBlank(message = "Connector name is required")
    private String namaConnector;

    @NotBlank(message = "Connector type is required")
    private String typeConnector;

    @NotBlank(message = "Status is required")
    private String status;

    @NotNull(message = "Price per KWh is required")
    private BigDecimal rpKwh;

    private Boolean isQueue;
}
