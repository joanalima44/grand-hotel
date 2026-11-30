package com.hotel.dto;

import com.hotel.entity.StatusReserva;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ReservaResponseDTO {

    private Long id;
    private LocalDate dataCheckIn;
    private LocalDate dataCheckOut;
    private BigDecimal valorTotal;
    private StatusReserva status;

    private Long quartoId;
    private Integer numeroQuarto;

    private Long hospedeId;
    private String nomeHospede;

    public ReservaResponseDTO(Long id,
            LocalDate dataCheckIn,
            LocalDate dataCheckOut,
            BigDecimal valorTotal,
            StatusReserva status,
            Long quartoId,
            Integer numeroQuarto,
            Long hospedeId,
            String nomeHospede) {

        this.id = id;
        this.dataCheckIn = dataCheckIn;
        this.dataCheckOut = dataCheckOut;
        this.valorTotal = valorTotal;
        this.status = status;
        this.quartoId = quartoId;
        this.numeroQuarto = numeroQuarto;
        this.hospedeId = hospedeId;
        this.nomeHospede = nomeHospede;
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDataCheckIn() {
        return dataCheckIn;
    }

    public LocalDate getDataCheckOut() {
        return dataCheckOut;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public StatusReserva getStatus() {
        return status;
    }

    public Long getQuartoId() {
        return quartoId;
    }

    public Integer getNumeroQuarto() {
        return numeroQuarto;
    }

    public Long getHospedeId() {
        return hospedeId;
    }

    public String getNomeHospede() {
        return nomeHospede;
    }
}