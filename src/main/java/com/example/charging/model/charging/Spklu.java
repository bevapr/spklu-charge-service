package com.example.charging.model.charging;

import com.example.charging.model.region.District;
import com.example.charging.model.region.PostalCode;
import com.example.charging.model.region.Province;
import com.example.charging.model.region.Regency;
import com.example.charging.model.region.Village;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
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
@Table(name = "M_SPKLU")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Spklu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_SPKLU")
    private Long id;

    @Column(name = "NAMA_SPKLU")
    private String namaSpklu;

    @Column(name = "ALAMAT_SPKLU")
    private String alamatSpklu;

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

    @Column(name = "KD_KELURAHAN")
    private String villageId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "KD_KELURAHAN",
            referencedColumnName = "KD_KELURAHAN",
            insertable = false,
            updatable = false
    )
    private Village village;

    @Column(name = "KODE_POS")
    private String kodepos;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "KODE_POS",
            referencedColumnName = "KODE_POS",
            insertable = false,
            updatable = false
    )
    private PostalCode postalCode;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "ID_SPKLU",
            referencedColumnName = "ID_SPKLU",
            insertable = false,
            updatable = false
    )
    private List<ChargeBox> chargeBoxes;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

}

