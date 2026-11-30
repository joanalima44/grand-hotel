package com.hotel.controller;

import com.hotel.dto.StatusReservaDTO;
import com.hotel.dto.ReservaRequestDTO;
import com.hotel.dto.ReservaResponseDTO;
import com.hotel.service.ReservaService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @PostMapping
    public ResponseEntity<ReservaResponseDTO> cadastrar(
            @Valid @RequestBody ReservaRequestDTO dto) {

        ReservaResponseDTO resposta = reservaService.cadastrar(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
    }

    @GetMapping
    public ResponseEntity<List<ReservaResponseDTO>> listarTodas() {

        return ResponseEntity.ok(reservaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservaResponseDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(reservaService.buscarPorId(id));
    }

    @GetMapping("/quarto/{quartoId}")
    public ResponseEntity<List<ReservaResponseDTO>> listarPorQuarto(
            @PathVariable Long quartoId) {

        return ResponseEntity.ok(
                reservaService.listarPorQuarto(quartoId)
        );
    }
    
    @GetMapping("/hospede/{hospedeId}")
    public ResponseEntity<List<ReservaResponseDTO>> listarPorHospede(
            @PathVariable Long hospedeId) {

        return ResponseEntity.ok(
                reservaService.listarPorHospede(hospedeId)
        );
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ReservaResponseDTO> atualizarStatus(
            @PathVariable Long id,
            @Valid @RequestBody StatusReservaDTO dto) {

        return ResponseEntity.ok(
                reservaService.atualizarStatus(id, dto.getStatus())
        );
    } 
}