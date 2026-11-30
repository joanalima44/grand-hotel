
package com.hotel.dto;

import com.hotel.entity.StatusReserva;
import jakarta.validation.constraints.NotNull;

public class StatusReservaDTO {

    @NotNull(message = "O novo status é obrigatório")
    private StatusReserva status;

    public StatusReserva getStatus() {
        return status;
    }

    public void setStatus(StatusReserva status) {
        this.status = status;
    }
}
