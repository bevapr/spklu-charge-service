package com.example.charging.dto.charging;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DistributorChargeBoxRequest{
    @NotBlank(message = "Distributor ID is required")
    private String id;

    @NotBlank(message = "Distributor name is required")
    private String distributor;
}
