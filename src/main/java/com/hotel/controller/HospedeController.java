package com.hotel.controller;

import com.hotel.dto.HospedeRequestDTO;
import com.hotel.dto.HospedeResponseDTO;
import com.hotel.service.HospedeService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hospedes")
public class HospedeController {

    private final HospedeService hospedeService;

    public HospedeController(HospedeService hospedeService) {
        this.hospedeService = hospedeService;
    }

    // CADASTRAR HÓSPEDE
    @PostMapping
    public ResponseEntity<HospedeResponseDTO> cadastrar(
            @Valid @RequestBody HospedeRequestDTO dto) {

        HospedeResponseDTO resposta = hospedeService.cadastrar(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
    }

    // LISTAR TODOS OS HÓSPEDES
    @GetMapping
    public ResponseEntity<List<HospedeResponseDTO>> listarTodos() {

        return ResponseEntity.ok(hospedeService.listarTodos());
    }

    // BUSCAR HÓSPEDE POR ID
    @GetMapping("/{id}")
    public ResponseEntity<HospedeResponseDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(hospedeService.buscarPorId(id));
    }

    // ATUALIZAR HÓSPEDE
    @PutMapping("/{id}")
    public ResponseEntity<HospedeResponseDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody HospedeRequestDTO dto) {

        return ResponseEntity.ok(hospedeService.atualizar(id, dto));
    }

    // EXCLUIR HÓSPEDE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        hospedeService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}