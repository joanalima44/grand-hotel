package com.hotel.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.hotel.dto.HospedeRequestDTO;
import com.hotel.dto.HospedeResponseDTO;
import com.hotel.dto.QuartoRequestDTO;
import com.hotel.dto.QuartoResponseDTO;
import com.hotel.dto.ReservaRequestDTO;
import com.hotel.entity.StatusReserva;
import com.hotel.service.HospedeService;
import com.hotel.service.QuartoService;
import com.hotel.service.ReservaService;

@Controller
public class PaginaController {

    private final QuartoService quartoService;
    private final HospedeService hospedeService;
    private final ReservaService reservaService;

    public PaginaController(QuartoService quartoService, HospedeService hospedeService, ReservaService reservaService) {
        this.quartoService = quartoService;
        this.hospedeService = hospedeService;
        this.reservaService = reservaService;
    }

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @GetMapping("/painel/quartos")
    public String listarQuartos(Model model) {

        model.addAttribute("quartos", quartoService.listarTodos());

        return "quartos";
    }

    @GetMapping("/painel/quartos/novo")
    public String novoQuarto(Model model) {

        model.addAttribute("quarto", new QuartoRequestDTO());

        return "novoquarto";
    }

    @PostMapping("/painel/quartos/novo")
    public String salvarQuarto(
        @ModelAttribute("quarto") QuartoRequestDTO dto) {

        quartoService.cadastrar(dto);

        return "redirect:/painel/quartos";
    }

    @GetMapping("/painel/quartos/editar/{id}")
    public String editarQuarto(@PathVariable Long id, Model model) {

        QuartoResponseDTO resposta = quartoService.buscarPorId(id);

        QuartoRequestDTO dto = new QuartoRequestDTO();
        dto.setNumero(resposta.getNumero());
        dto.setDescricao(resposta.getDescricao());
        dto.setTipo(resposta.getTipo());
        dto.setCapacidade(resposta.getCapacidade());
        dto.setPrecoDiaria(resposta.getPrecoDiaria());

        model.addAttribute("quarto", dto);
        model.addAttribute("quartoId", id);

        return "editarquarto";
    }

    @PostMapping("/painel/quartos/editar/{id}")
    public String atualizarQuarto(
            @PathVariable Long id,
            @ModelAttribute("quarto") QuartoRequestDTO dto) {

        quartoService.atualizar(id, dto);

        return "redirect:/painel/quartos";
    }

    @PostMapping("/painel/quartos/{id}/manutencao")
    public String alterarManutencao(
        @PathVariable Long id,
        @RequestParam boolean emManutencao,
        RedirectAttributes redirectAttributes) {

        quartoService.alterarManutencao(id, emManutencao);

        redirectAttributes.addFlashAttribute("sucesso",
            emManutencao
            ? "Quarto colocado em manutenção com sucesso!"
            : "Quarto liberado para uso com sucesso!");

        return "redirect:/painel/quartos";
    }

    @PostMapping("/painel/quartos/excluir/{id}")
    public String excluirQuarto(
        @PathVariable Long id,
        RedirectAttributes redirectAttributes) {

        try {
            quartoService.excluir(id);

            redirectAttributes.addFlashAttribute(
                "sucesso", "Quarto excluído com sucesso!"
            );

        } catch (RuntimeException ex) {

            redirectAttributes.addFlashAttribute(
                "erro", ex.getMessage()
            );
        }

        return "redirect:/painel/quartos";
    }

    @GetMapping("/painel/hospedes")
    public String listarHospedes(Model model) {

        model.addAttribute("hospedes", hospedeService.listarTodos());

        return "hospedes";
    }

    @GetMapping("/painel/hospedes/novo")
    public String novoHospede(Model model) {

        model.addAttribute("hospede", new HospedeRequestDTO());

        return "novohospede";
    }

    @PostMapping("/painel/hospedes/novo")
    public String salvarHospede(
            @ModelAttribute("hospede") HospedeRequestDTO dto,
            RedirectAttributes redirectAttributes) {

        hospedeService.cadastrar(dto);

        redirectAttributes.addFlashAttribute(
            "sucesso", "Hóspede cadastrado com sucesso!"
        );

        return "redirect:/painel/hospedes";
    }

    @GetMapping("/painel/hospedes/editar/{id}")
    public String editarHospede(@PathVariable Long id, Model model) {

        HospedeResponseDTO resposta = hospedeService.buscarPorId(id);

        HospedeRequestDTO dto = new HospedeRequestDTO();
        dto.setNome(resposta.getNome());
        dto.setEmail(resposta.getEmail());
        dto.setCpf(resposta.getCpf());
        dto.setTelefone(resposta.getTelefone());

        model.addAttribute("hospede", dto);
        model.addAttribute("hospedeId", id);

        return "editarhospede";
    }

    @PostMapping("/painel/hospedes/editar/{id}")
    public String atualizarHospede(
        @PathVariable Long id,
        @ModelAttribute("hospede") HospedeRequestDTO dto,
        RedirectAttributes redirectAttributes) {

        hospedeService.atualizar(id, dto);

        redirectAttributes.addFlashAttribute(
        "sucesso", "Hóspede atualizado com sucesso!"
        );

        return "redirect:/painel/hospedes";
    }

    @PostMapping("/painel/hospedes/excluir/{id}")
    public String excluirHospede(
        @PathVariable Long id,
        RedirectAttributes redirectAttributes) {

        try {
            hospedeService.excluir(id);

            redirectAttributes.addFlashAttribute(
                "sucesso", "Hóspede excluído com sucesso."
            );

        } catch (RuntimeException ex) {

            redirectAttributes.addFlashAttribute(
                "erro", ex.getMessage()
            );
        }

        return "redirect:/painel/hospedes";
    }

    @GetMapping("/painel/reservas")
    public String listarReservas(Model model) {

        model.addAttribute("reservas", reservaService.listarTodas());

        return "reservas";
    }

    @GetMapping("/painel/reservas/novo")
    public String novaReserva(Model model) {

        model.addAttribute("reserva", new ReservaRequestDTO());
        model.addAttribute("quartos", quartoService.listarTodos());
        model.addAttribute("hospedes", hospedeService.listarTodos());

        return "novareserva";
    }

    @PostMapping("/painel/reservas/novo")
    public String salvarReserva(
            @ModelAttribute("reserva") ReservaRequestDTO dto,
            RedirectAttributes redirectAttributes) {

        try {
            reservaService.cadastrar(dto);

            redirectAttributes.addFlashAttribute(
                "sucesso", "Reserva cadastrada com sucesso!"
            );

        } catch (RuntimeException ex) {

            redirectAttributes.addFlashAttribute(
                "erro", ex.getMessage()
            );
        }

        return "redirect:/painel/reservas";
    }

    @PostMapping("/painel/reservas/{id}/status")
    public String atualizarStatusReserva(
        @PathVariable Long id,
        @RequestParam StatusReserva status,
        RedirectAttributes redirectAttributes) {
    
    try {
        reservaService.atualizarStatus(id, status);

        redirectAttributes.addFlashAttribute(
            "sucesso", "Status da reserva atualizado com sucesso!"
        );

    } catch (RuntimeException ex) {

        redirectAttributes.addFlashAttribute(
            "erro", ex.getMessage()
        );
    }

        return "redirect:/painel/reservas";
    }

    @PostMapping("/painel/reservas/{id}/excluir")
    public String excluirReserva(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            reservaService.excluir(id);

            redirectAttributes.addFlashAttribute(
                "sucesso", "Reserva excluída com sucesso!"
            );

        } catch (RuntimeException ex) {

            redirectAttributes.addFlashAttribute(
                "erro", ex.getMessage()
            );
        }

        return "redirect:/painel/reservas";
    }
}
