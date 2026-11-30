package com.hotel.repository;

import com.hotel.entity.Hospede;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface HospedeRepository extends JpaRepository<Hospede, Long> {
    Optional<Hospede> findByEmail(String email);
    Optional<Hospede> findByCpf(String cpf);
    boolean existsByEmail(String email);
    boolean existsByCpf(String cpf);
}
