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
@Table(name = "M_KDPROVINSI")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Province {
    @Id
    @Column(name = "KD_PROVINSI")
    private String provinceId;

    @Column(name = "NAMA_PROVINSI")
    private String provinceName;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;
}
