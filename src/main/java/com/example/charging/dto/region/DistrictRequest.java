package com.example.charging.dto.region;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DistrictRequest {

    @NotBlank(message = "District ID is required")
    private String districtId;

    @NotBlank(message = "District name is required")
    private String districtName;

    @NotBlank(message = "Regency ID is required")
    private String regencyId;
}
