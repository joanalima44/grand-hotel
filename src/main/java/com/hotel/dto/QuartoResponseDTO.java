package com.hotel.dto;

import com.hotel.entity.TipoQuarto;
import com.hotel.entity.StatusQuarto;

import java.math.BigDecimal;

public class QuartoResponseDTO {

    private Long id;
    private Integer numero;
    private String descricao;
    private TipoQuarto tipo;
    private Integer capacidade;
    private BigDecimal precoDiaria;
    private StatusQuarto status;

    public QuartoResponseDTO(Long id, Integer numero,
            String descricao, TipoQuarto tipo,
            Integer capacidade, BigDecimal precoDiaria,
            StatusQuarto status) {

        this.id = id;
        this.numero = numero;
        this.descricao = descricao;
        this.tipo = tipo;
        this.capacidade = capacidade;
        this.precoDiaria = precoDiaria;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Integer getNumero() {
        return numero;
    }

    public String getDescricao() {
        return descricao;
    }

    public TipoQuarto getTipo() {
        return tipo;
    }

    public Integer getCapacidade() {
        return capacidade;
    }

    public BigDecimal getPrecoDiaria() {
        return precoDiaria;
    }

    public StatusQuarto getStatus() {
        return status;
    }
}
