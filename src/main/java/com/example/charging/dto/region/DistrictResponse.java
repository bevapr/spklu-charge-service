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
public class DistrictResponse {
    private String districtId;
    private String districtName;
    private String regencyId;
    private LocalDateTime createdAt;
}
