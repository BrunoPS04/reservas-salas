package br.com.senai.reservas.controller;

import br.com.senai.reservas.dto.CancelamentoResponseDTO;
import br.com.senai.reservas.dto.ReservaRequestDTO;
import br.com.senai.reservas.dto.ReservaResponseDTO;
import br.com.senai.reservas.model.StatusReserva;
import br.com.senai.reservas.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @PostMapping
    public ResponseEntity<ReservaResponseDTO> cadastrar(@RequestBody @Valid ReservaRequestDTO request) {
        ReservaResponseDTO criada = reservaService.cadastrar(request);
        return ResponseEntity.created(URI.create("/reservas/" + criada.getId())).body(criada);   // 201
    }

    @GetMapping
    public List<ReservaResponseDTO> listar(@RequestParam(required = false) Long salaId,
                                           @RequestParam(required = false) StatusReserva status) {
        return reservaService.listar(salaId, status);
    }

    @GetMapping("/{id}")
    public ReservaResponseDTO buscarPorId(@PathVariable Long id) {
        return reservaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public ReservaResponseDTO atualizar(@PathVariable Long id, @RequestBody @Valid ReservaRequestDTO request) {
        return reservaService.atualizar(id, request);
    }

    // Cancelar altera parcialmente um recurso existente (só o status) -> PATCH.
    // Não é DELETE: a reserva continua existindo, com status CANCELADA.
    @PatchMapping("/{id}/cancelamento")
    public CancelamentoResponseDTO cancelar(@PathVariable Long id) {
        return reservaService.cancelar(id);
    }
}
