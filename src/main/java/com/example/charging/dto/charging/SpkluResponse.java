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
public class SpkluResponse {
    private Long id;
    private String namaSpklu;
    private String alamatSpklu;
    private String provinceId;
    private String regencyId;
    private String districtId;
    private String villageId;
    private String kodepos;
    private Long chargeBoxCount;
    private LocalDateTime createdAt;
}