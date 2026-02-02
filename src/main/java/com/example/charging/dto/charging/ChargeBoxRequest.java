package com.example.charging.dto.charging;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ChargeBoxRequest {
    @NotBlank(message = "ChargeBox ID is required")
    private String id;

    @NotNull(message = "SPKLU ID is required")
    private Long spkluId;

    @NotBlank(message = "ChargeBox name is required")
    private String namaChargebox;

    @NotBlank(message = "Brand is required")
    private String merek;

    @NotBlank(message = "Type is required")
    private String type;

    @NotNull(message = "Power is required")
    private Integer dayaChargebox;

    @NotBlank(message = "Status is required")
    private String status;

    private Boolean isActive;

    private String distributorId;
}
