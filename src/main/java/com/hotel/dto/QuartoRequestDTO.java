package com.hotel.dto;

import com.hotel.entity.TipoQuarto;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class QuartoRequestDTO {

    @NotNull(message = "O número do quarto é obrigatório")
    @Positive(message = "O número deve ser positivo")
    private Integer numero;

    @NotBlank(message = "A descrição do quarto é obrigatória")
    private String descricao;

    @NotNull(message = "O tipo do quarto é obrigatório")
    private TipoQuarto tipo;

    @NotNull(message = "A capacidade é obrigatória")
    @Positive(message = "A capacidade deve ser positiva")
    private Integer capacidade;

    @NotNull(message = "O preço da diária é obrigatório")
    @DecimalMin(value = "0.0", inclusive = false,
            message = "O preço deve ser maior que zero")
    private BigDecimal precoDiaria;

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public TipoQuarto getTipo() {
        return tipo;
    }

    public void setTipo(TipoQuarto tipo) {
        this.tipo = tipo;
    }

    public Integer getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(Integer capacidade) {
        this.capacidade = capacidade;
    }

    public BigDecimal getPrecoDiaria() {
        return precoDiaria;
    }

    public void setPrecoDiaria(BigDecimal precoDiaria) {
        this.precoDiaria = precoDiaria;
    }
}
