package com.example.charging.repository.charging;

import com.example.charging.model.charging.Spklu;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpkluRepository extends JpaRepository<Spklu, Long> {
    boolean existsByNamaSpkluIgnoreCase(String namaSpklu);
    boolean existsByNamaSpkluIgnoreCaseAndIdNot(String namaSpklu, Long id);
}
