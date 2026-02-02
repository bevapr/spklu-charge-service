package com.example.charging.model.region;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "M_KDKODEPOS")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PostalCode {
    @Id
    @Column(name = "ID")
    private String id;

    @Column(name = "PROVINSI")
    private String provinceId;

    @Column(name = "KABUPATEN")
    private String regencyId;

    @Column(name = "KECAMATAN")
    private String districtId;

    @Column(name = "KELURAHAN")
    private String villageId;

    @Column(name = "KODE_POS", unique = true)
    private String kodepos;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;
}
