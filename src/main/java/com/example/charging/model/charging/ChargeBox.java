package com.example.charging.model.charging;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "M_CHARGEBOX")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChargeBox {

    @Id
    @Column(name = "CHARGEBOX_ID")
    private String id;

    @Column(name = "ID_SPKLU")
    private Long spkluId;

    @Column(name = "NAMA_CHARGEBOX")
    private String namaChargebox;

    @Column(name = "MEREK")
    private String merek;

    @Column(name = "TYPE")
    private String type;

    @Column(name = "DAYA_CHARGEBOX")
    private Integer dayaChargebox;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "IS_ACTIVE")
    private Boolean isActive;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "ID_SPKLU",
            referencedColumnName = "ID_SPKLU",
            insertable = false,
            updatable = false
    )
    private Spklu spklu;

    @Column(name = "DISTRIBUTOR_CHARGEBOX")
    private String distributorId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "DISTRIBUTOR_CHARGEBOX",
            referencedColumnName = "DISTRIBUTOR_ID",
            insertable = false,
            updatable = false
    )
    private DistributorChargeBox distributor;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "CHARGEBOX_ID",
            referencedColumnName = "CHARGEBOX_ID",
            insertable = false,
            updatable = false
    )
    private List<Connector> connectors;
}

