package com.hotel.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hotel.dto.HospedeRequestDTO;
import com.hotel.dto.HospedeResponseDTO;
import com.hotel.entity.Hospede;
import com.hotel.exception.ConflitoException;
import com.hotel.exception.RecursoException;
import com.hotel.exception.RegraException;
import com.hotel.repository.HospedeRepository;
import com.hotel.repository.ReservaRepository;

@Service
public class HospedeService {

    private final HospedeRepository hospedeRepository;
    private final ReservaRepository reservaRepository;

    public HospedeService(HospedeRepository hospedeRepository,
                          ReservaRepository reservaRepository) {
        this.hospedeRepository = hospedeRepository;
        this.reservaRepository = reservaRepository;
    }

    public HospedeResponseDTO cadastrar(HospedeRequestDTO dto) {

        if (hospedeRepository.existsByEmail(dto.getEmail())) {
            throw new ConflitoException("Este email já está cadastrado");
        }

        if (hospedeRepository.existsByCpf(dto.getCpf())) {
            throw new ConflitoException("Este CPF já está cadastrado");
        }

        Hospede hospede = new Hospede();

        hospede.setNome(dto.getNome());
        hospede.setEmail(dto.getEmail());
        hospede.setCpf(dto.getCpf());
        hospede.setTelefone(dto.getTelefone());

        hospede = hospedeRepository.save(hospede);

        return converterParaDTO(hospede);
    }

    public List<HospedeResponseDTO> listarTodos() {

        return hospedeRepository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public HospedeResponseDTO buscarPorId(Long id) {

        Hospede hospede = buscarHospede(id);

        return converterParaDTO(hospede);
    }

    public HospedeResponseDTO atualizar(Long id,
                                        HospedeRequestDTO dto) {

        Hospede hospede = buscarHospede(id);

        if (!hospede.getEmail().equals(dto.getEmail())
                && hospedeRepository.existsByEmail(dto.getEmail())) {
            throw new ConflitoException("Este email já está cadastrado");
        }

        if (!hospede.getCpf().equals(dto.getCpf())
                && hospedeRepository.existsByCpf(dto.getCpf())) {
            throw new ConflitoException("Este CPF já está cadastrado");
        }

        hospede.setNome(dto.getNome());
        hospede.setEmail(dto.getEmail());
        hospede.setCpf(dto.getCpf());
        hospede.setTelefone(dto.getTelefone());

        hospede = hospedeRepository.save(hospede);

        return converterParaDTO(hospede);
    }

    public void excluir(Long id) {

        Hospede hospede = buscarHospede(id);

        if (!reservaRepository.findByHospedeId(id).isEmpty()) {
            throw new RegraException(
                    "Não é possível excluir um hóspede que possui reservas"
            );
        }

        hospedeRepository.delete(hospede);
    }

    public Hospede buscarHospede(Long id) {

        return hospedeRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoException("Hóspede não encontrado"));
    }

    private HospedeResponseDTO converterParaDTO(Hospede hospede) {

        return new HospedeResponseDTO(
                hospede.getId(),
                hospede.getNome(),
                hospede.getEmail(),
                hospede.getCpf(),
                hospede.getTelefone(),
                hospede.getDataCadastro()
        );
    }
}