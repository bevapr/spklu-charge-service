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
@Table(name = "M_KDKABUPATEN")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Regency {

    @Id
    @Column(name = "KD_KABUPATEN")
    private String regencyId;

    @Column(name = "NAMA_KABUPATEN")
    private String regencyName;

    @Column(name = "KD_PROVINSI")
    private String provinceId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "KD_PROVINSI",
            referencedColumnName = "KD_PROVINSI",
            insertable = false,
            updatable = false
    )
    private Province province;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

}
