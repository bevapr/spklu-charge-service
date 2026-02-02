package com.example.charging.model.charging;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "M_DISTRIBUTOR_CHARGERBOX")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DistributorChargeBox {
    @Id
    @Column(name = "DISTRIBUTOR_ID")
    private String id;

    @Column(name = "DISTRIBUTOR")
    private String distributor;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "distributor", fetch = FetchType.LAZY)
    private List<ChargeBox> chargeBoxes;

}
