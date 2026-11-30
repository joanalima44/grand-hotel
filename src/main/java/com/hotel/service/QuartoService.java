package com.hotel.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hotel.dto.QuartoRequestDTO;
import com.hotel.dto.QuartoResponseDTO;
import com.hotel.entity.Quarto;
import com.hotel.entity.StatusQuarto;
import com.hotel.entity.StatusReserva;
import com.hotel.exception.ConflitoException;
import com.hotel.exception.RecursoException;
import com.hotel.exception.RegraException;
import com.hotel.repository.QuartoRepository;
import com.hotel.repository.ReservaRepository;

@Service
public class QuartoService {

    private final QuartoRepository quartoRepository;
    private final ReservaRepository reservaRepository;

    public QuartoService(QuartoRepository quartoRepository,
                         ReservaRepository reservaRepository) {
        this.quartoRepository = quartoRepository;
        this.reservaRepository = reservaRepository;
    }

    @Transactional
    public QuartoResponseDTO cadastrar(QuartoRequestDTO dto) {

        if (dto.getNumero() == null || dto.getNumero() < 1) {
            throw new RegraException(
                "O número do quarto deve ser maior ou igual a 1");
        }

        if (quartoRepository.existsByNumero(dto.getNumero())) {
            throw new ConflitoException("Já existe um quarto com esse número");
        }

        Quarto quarto = new Quarto();

        quarto.setNumero(dto.getNumero());
        quarto.setDescricao(dto.getDescricao());
        quarto.setTipo(dto.getTipo());
        quarto.setCapacidade(dto.getCapacidade());
        quarto.setPrecoDiaria(dto.getPrecoDiaria());
        quarto.setStatus(StatusQuarto.DISPONIVEL);

        quarto = quartoRepository.save(quarto);

        return converterParaDTO(quarto);
    }

    public List<QuartoResponseDTO> listarTodos() {
        return quartoRepository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public QuartoResponseDTO buscarPorId(Long id) {
        Quarto quarto = buscarQuarto(id);
        return converterParaDTO(quarto);
    }

    @Transactional
    public QuartoResponseDTO atualizar(Long id, QuartoRequestDTO dto) {

        Quarto quarto = buscarQuarto(id);

        if (!quarto.getNumero().equals(dto.getNumero())
                && quartoRepository.existsByNumero(dto.getNumero())) {
            throw new ConflitoException("Já existe um quarto com esse número");
        }

        quarto.setNumero(dto.getNumero());
        quarto.setDescricao(dto.getDescricao());
        quarto.setTipo(dto.getTipo());
        quarto.setCapacidade(dto.getCapacidade());
        quarto.setPrecoDiaria(dto.getPrecoDiaria());

        quarto = quartoRepository.save(quarto);

        return converterParaDTO(quarto);
    }

    @Transactional
    public QuartoResponseDTO alterarManutencao(Long id, boolean emManutencao) {

        Quarto quarto = buscarQuarto(id);

        if (emManutencao) {

            boolean possuiReservaHoje = reservaRepository.existeReservaAtivaNoDia(
                id,
                StatusReserva.ATIVA,
                LocalDate.now()
            );

            if (possuiReservaHoje) {
                throw new RegraException(
                    "Não é possível colocar em manutenção um quarto com reserva ativa para hoje"
                );
            }

            quarto.setStatus(StatusQuarto.MANUTENCAO);

        } else {
            quarto.setStatus(StatusQuarto.DISPONIVEL);
        }

        quarto = quartoRepository.save(quarto);

        return converterParaDTO(quarto);
    }


    @Transactional
    public void excluir(Long id) {

        Quarto quarto = buscarQuarto(id);

        if (!reservaRepository.findByQuartoId(id).isEmpty()) {
            throw new RegraException(
                    "Não é possível excluir um quarto que possui reservas");
        }

        quartoRepository.delete(quarto);
    }

    public List<QuartoResponseDTO> buscarPorDescricao(String descricao) {

        return quartoRepository
                .findByDescricaoContainingIgnoreCase(descricao)
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public Quarto buscarQuarto(Long id) {
        return quartoRepository.findById(id)
                .orElseThrow(() ->
                    new RecursoException("Quarto não encontrado"));
    }

    private QuartoResponseDTO converterParaDTO(Quarto quarto) {
    StatusQuarto status = quarto.getStatus();

    if (status != StatusQuarto.MANUTENCAO) {
        boolean reservado = reservaRepository.existeReservaAtivaNoDia(
            quarto.getId(),
            StatusReserva.ATIVA,
            LocalDate.now()
        );

        status = reservado
            ? StatusQuarto.RESERVADO
            : StatusQuarto.DISPONIVEL;
    }

    return new QuartoResponseDTO(
        quarto.getId(),
        quarto.getNumero(),
        quarto.getDescricao(),
        quarto.getTipo(),
        quarto.getCapacidade(),
        quarto.getPrecoDiaria(),
        status
    );
    }
}
