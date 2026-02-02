package com.example.charging.dto.region;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class VillageResponse {
    private String villageId;
    private String villageName;
    private String districtId;
    private LocalDateTime createdAt;
}
