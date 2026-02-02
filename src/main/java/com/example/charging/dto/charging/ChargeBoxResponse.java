package com.example.charging.dto.charging;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ChargeBoxResponse {
    private String id;
    private Long spkluId;
    private String namaChargebox;
    private String merek;
    private String type;
    private Integer dayaChargebox;
    private String status;
    private Boolean isActive;
    private String distributorId;
    private LocalDateTime createdAt;
    private SpkluInfoResponse spkluInfo;
    private DistributorInfoResponse distributorInfo;
    private Long connectorCount;
}
