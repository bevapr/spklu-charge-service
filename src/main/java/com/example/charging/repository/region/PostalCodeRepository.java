package com.example.charging.repository.region;

import com.example.charging.model.region.PostalCode;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PostalCodeRepository extends JpaRepository<PostalCode, String> {
    boolean existsByKodepos(String kodepos);
}
