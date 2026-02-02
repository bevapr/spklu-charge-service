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
public class RegencyRequest {

    @NotBlank(message = "Regency ID is required")
    private String regencyId;

    @NotBlank(message = "Regency name is required")
    private String regencyName;

    @NotBlank(message = "Province ID is required")
    private String provinceId;
}
