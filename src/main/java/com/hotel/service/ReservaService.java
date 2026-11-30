package com.hotel.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hotel.dto.ReservaRequestDTO;
import com.hotel.dto.ReservaResponseDTO;
import com.hotel.entity.Hospede;
import com.hotel.entity.Quarto;
import com.hotel.entity.Reserva;
import com.hotel.entity.StatusQuarto;
import com.hotel.entity.StatusReserva;
import com.hotel.exception.ConflitoException;
import com.hotel.exception.RecursoException;
import com.hotel.exception.RegraException;
import com.hotel.repository.ReservaRepository;


@Service
@Transactional(readOnly = true)
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final QuartoService quartoService;
    private final HospedeService hospedeService;

    public ReservaService(ReservaRepository reservaRepository,
                          QuartoService quartoService,
                          HospedeService hospedeService) {
        this.reservaRepository = reservaRepository;
        this.quartoService = quartoService;
        this.hospedeService = hospedeService;
    }

    @Transactional
    public ReservaResponseDTO cadastrar(ReservaRequestDTO dto) {

        validarDatas(dto.getDataCheckIn(), dto.getDataCheckOut());

        Quarto quarto = quartoService.buscarQuarto(dto.getQuartoId());
        Hospede hospede = hospedeService.buscarHospede(dto.getHospedeId());

        if (quarto.getStatus() == StatusQuarto.MANUTENCAO) {
            throw new RegraException(
                    "Não é possível reservar um quarto em manutenção"
            );
        }

        boolean existeConflito = !reservaRepository
                .findByQuartoIdAndStatusAndDataCheckInLessThanAndDataCheckOutGreaterThan(
                        quarto.getId(),
                        StatusReserva.ATIVA,
                        dto.getDataCheckOut(),
                        dto.getDataCheckIn()
                ).isEmpty();

        if (existeConflito) {
            throw new ConflitoException(
                    "O quarto já possui uma reserva nesse período"
            );
        }

        Reserva reserva = new Reserva();

        reserva.setDataCheckIn(dto.getDataCheckIn());
        reserva.setDataCheckOut(dto.getDataCheckOut());
        reserva.setQuarto(quarto);
        reserva.setHospede(hospede);
        reserva.setStatus(StatusReserva.ATIVA);

        long quantidadeDiarias = ChronoUnit.DAYS.between(
                dto.getDataCheckIn(),
                dto.getDataCheckOut()
        );

        BigDecimal valorTotal = quarto.getPrecoDiaria()
                .multiply(BigDecimal.valueOf(quantidadeDiarias));

        reserva.setValorTotal(valorTotal);

        reserva = reservaRepository.save(reserva);

        return converterParaDTO(reserva);
    }

    public List<ReservaResponseDTO> listarTodas() {

        return reservaRepository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public ReservaResponseDTO buscarPorId(Long id) {

        Reserva reserva = buscarReserva(id);

        return converterParaDTO(reserva);
    }

    public List<ReservaResponseDTO> listarPorQuarto(Long quartoId) {

        quartoService.buscarQuarto(quartoId);

        return reservaRepository.findByQuartoId(quartoId)
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public List<ReservaResponseDTO> listarPorHospede(Long hospedeId) {

        hospedeService.buscarHospede(hospedeId);

        return reservaRepository.findByHospedeId(hospedeId)
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    @Transactional
    public ReservaResponseDTO atualizarStatus(
            Long id, StatusReserva novoStatus) {

        Reserva reserva = buscarReserva(id);

        if (reserva.getStatus() == StatusReserva.CANCELADA) {
            throw new RegraException(
                    "Uma reserva cancelada não pode ser alterada"
            );
        }

        if (reserva.getStatus() == StatusReserva.FINALIZADA) {
            throw new RegraException(
                    "Uma reserva finalizada não pode ser alterada"
            );
        }

        if (novoStatus == StatusReserva.CANCELADA) {
            return cancelar(id);
        }

        if (novoStatus == StatusReserva.ATIVA) {
            throw new RegraException(
                    "Não é permitido reativar uma reserva por esta operação"
            );
        }

        if (novoStatus == StatusReserva.FINALIZADA) {

            if (LocalDate.now().isBefore(reserva.getDataCheckOut())) {
                throw new RegraException(
                        "A reserva só pode ser finalizada na data do check-out ou depois."
                );
            }

            reserva.setStatus(StatusReserva.FINALIZADA);
        }

        reserva = reservaRepository.save(reserva);

        return converterParaDTO(reserva);
    }

    @Transactional
    public ReservaResponseDTO cancelar(Long id) {

        Reserva reserva = buscarReserva(id);

        if (reserva.getStatus() != StatusReserva.ATIVA) {
            throw new RegraException(
                    "Somente reservas ativas podem ser canceladas"
            );
        }

        if (!LocalDate.now().isBefore(reserva.getDataCheckIn())) {
            throw new RegraException(
                    "A reserva não pode ser cancelada após o início do check-in"
            );
        }

        reserva.setStatus(StatusReserva.CANCELADA);

        reserva = reservaRepository.save(reserva);

        return converterParaDTO(reserva);
    }

    @Transactional
    public void excluir(Long id) {

        Reserva reserva = buscarReserva(id);

        reservaRepository.delete(reserva);
    }

    public Reserva buscarReserva(Long id) {

        return reservaRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoException("Reserva não encontrada"));
    }

    private void validarDatas(LocalDate checkIn, LocalDate checkOut) {

        if (checkIn == null || checkOut == null) {
            throw new RegraException(
                    "As datas de check-in e check-out são obrigatórias"
            );
        }

        if (!checkOut.isAfter(checkIn)) {
            throw new RegraException(
                    "A data de check-out não pode vir antes do check-in"
            );
        }

        if (checkIn.isBefore(LocalDate.now())) {
            throw new RegraException(
                    "A data de check-in não pode estar no passado"
            );
        }
    }

    private ReservaResponseDTO converterParaDTO(Reserva reserva) {

        return new ReservaResponseDTO(
                reserva.getId(),
                reserva.getDataCheckIn(),
                reserva.getDataCheckOut(),
                reserva.getValorTotal(),
                reserva.getStatus(),
                reserva.getQuarto().getId(),
                reserva.getQuarto().getNumero(),
                reserva.getHospede().getId(),
                reserva.getHospede().getNome()
        );
    }
}