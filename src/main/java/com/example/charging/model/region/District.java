package com.example.charging.model.region;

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

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "M_KDKECAMATAN")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class District {

    @Id
    @Column(name = "KD_KECAMATAN")
    private String districtId;

    @Column(name = "NAMA_KECAMATAN")
    private String districtName;

    @Column(name = "KD_KABUPATEN")
    private String regencyId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "KD_KABUPATEN",
            referencedColumnName = "KD_KABUPATEN",
            insertable = false,
            updatable = false
    )
    private Regency regency;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

}
