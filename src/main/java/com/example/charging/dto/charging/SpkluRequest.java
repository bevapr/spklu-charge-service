package com.example.charging.dto.charging;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SpkluRequest {

    @NotBlank(message = "SPKLU name is required")
    private String namaSpklu;

    @NotBlank(message = "SPKLU address is required")
    private String alamatSpklu;

    @NotBlank(message = "Province ID is required")
    private String provinceId;

    @NotBlank(message = "Regency ID is required")
    private String regencyId;

    @NotBlank(message = "District ID is required")
    private String districtId;

    @NotBlank(message = "Village ID is required")
    private String villageId;

    @NotBlank(message = "Postal code is required")
    @Pattern(
            regexp = "\\d{5}",
            message = "Postal code must be exactly 5 digits"
    )
    private String kodepos;
}