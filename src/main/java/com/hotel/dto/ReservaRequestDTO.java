package com.hotel.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class ReservaRequestDTO {

    @NotNull(message = "A data de check-in é obrigatória")
    private LocalDate dataCheckIn;

    @NotNull(message = "A data de check-out é obrigatória")
    private LocalDate dataCheckOut;

    @NotNull(message = "O quarto é obrigatório")
    private Long quartoId;

    @NotNull(message = "O hóspede é obrigatório")
    private Long hospedeId;

    public LocalDate getDataCheckIn() {
        return dataCheckIn;
    }

    public void setDataCheckIn(LocalDate dataCheckIn) {
        this.dataCheckIn = dataCheckIn;
    }

    public LocalDate getDataCheckOut() {
        return dataCheckOut;
    }

    public void setDataCheckOut(LocalDate dataCheckOut) {
        this.dataCheckOut = dataCheckOut;
    }

    public Long getQuartoId() {
        return quartoId;
    }

    public void setQuartoId(Long quartoId) {
        this.quartoId = quartoId;
    }

    public Long getHospedeId() {
        return hospedeId;
    }

    public void setHospedeId(Long hospedeId) {
        this.hospedeId = hospedeId;
    }
}