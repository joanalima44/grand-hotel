package com.hotel.controller;

import com.hotel.dto.QuartoRequestDTO;
import com.hotel.dto.QuartoResponseDTO;
import com.hotel.service.QuartoService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quartos")
public class QuartoController {

    private final QuartoService quartoService;

    public QuartoController(QuartoService quartoService) {
        this.quartoService = quartoService;
    }

    @PostMapping
    public ResponseEntity<QuartoResponseDTO> cadastrar(
            @Valid @RequestBody QuartoRequestDTO dto) {

        QuartoResponseDTO resposta = quartoService.cadastrar(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
    }

    @GetMapping
    public ResponseEntity<List<QuartoResponseDTO>> listarTodos() {

        return ResponseEntity.ok(quartoService.listarTodos());
    }
    
    @GetMapping("/busca")
    public ResponseEntity<List<QuartoResponseDTO>> buscarPorDescricao(
            @RequestParam String descricao) {

        return ResponseEntity.ok(quartoService.buscarPorDescricao(descricao));
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuartoResponseDTO> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(quartoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuartoResponseDTO> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody QuartoRequestDTO dto) {

        return ResponseEntity.ok(quartoService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        quartoService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}