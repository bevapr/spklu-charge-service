package com.example.charging.dto.charging;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ConnectorResponse {
    private String id;
    private String chargeboxId;
    private String namaConnector;
    private String typeConnector;
    private String status;
    private BigDecimal rpKwh;
    private Boolean isQueue;
    private LocalDateTime createdAt;
}
