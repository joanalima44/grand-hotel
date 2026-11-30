package com.hotel.repository;

import com.hotel.entity.Quarto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface QuartoRepository extends JpaRepository<Quarto, Long> {

    Optional<Quarto> findByNumero(Integer numero);

    boolean existsByNumero(Integer numero);

    List<Quarto> findByDescricaoContainingIgnoreCase(String descricao);
}
