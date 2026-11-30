package com.hotel.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hotel.entity.Reserva;
import com.hotel.entity.StatusReserva;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    List<Reserva> findByQuartoId(Long quartoId);
    List<Reserva> findByHospedeId(Long hospedeId);
    List<Reserva> findByStatus(StatusReserva status);

    @Query("""
        SELECT CASE WHEN COUNT(r) > 0 THEN true ELSE false END
        FROM Reserva r
        WHERE r.quarto.id = :quartoId
        AND r.status = :status
        AND r.dataCheckIn <= :hoje
        AND r.dataCheckOut > :hoje
    """)
    boolean existeReservaAtivaNoDia(
        @Param("quartoId") Long quartoId,
        @Param("status") StatusReserva status,
        @Param("hoje") LocalDate hoje
    );

    List<Reserva> findByQuartoIdAndStatusAndDataCheckInLessThanAndDataCheckOutGreaterThan(
            Long quartoId,
            StatusReserva status,
            LocalDate dataCheckOut,
            LocalDate dataCheckIn
    );
}
