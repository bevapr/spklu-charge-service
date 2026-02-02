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
public class ProvinceRequest {

    @NotBlank(message = "Province ID is required")
    private String provinceId;

    @NotBlank(message = "Province name is required")
    private String provinceName;
}
