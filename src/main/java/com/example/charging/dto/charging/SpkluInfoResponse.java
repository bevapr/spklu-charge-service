package com.example.charging.dto.charging;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SpkluInfoResponse {
    private Long id;
    private String namaSpklu;
    private String alamatSpklu;
    private String provinceId;
    private String regencyId;
    private String districtId;
    private String villageId;
    private String kodepos;
}
