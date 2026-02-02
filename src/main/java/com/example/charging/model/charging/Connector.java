package com.example.charging.model.charging;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "M_CONNECTOR")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Connector {

    @Id
    @Column(name = "CONNECTOR_ID")
    private String id;

    @Column(name = "CHARGEBOX_ID")
    private String chargeboxId;

    @Column(name = "NAMA_CONNECTOR")
    private String namaConnector;

    @Column(name = "TYPE_CONNECTOR")
    private String typeConnector;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "RPKWH")
    private BigDecimal rpKwh;

    @Column(name = "IS_QUEUE")
    private Boolean isQueue;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "CHARGEBOX_ID",
            referencedColumnName = "CHARGEBOX_ID",
            insertable = false,
            updatable = false
    )
    private ChargeBox chargeBox;
}
