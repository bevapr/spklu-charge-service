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
@Table(name = "M_KDKELURAHAN")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Village {

    @Id
    @Column(name = "KD_KELURAHAN")
    private String villageId;

    @Column(name = "NAMA_KELURAHAN")
    private String villageName;

    @Column(name = "KD_KECAMATAN")
    private String districtId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "KD_KECAMATAN",
            referencedColumnName = "KD_KECAMATAN",
            insertable = false,
            updatable = false
    )
    private District district;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

}
