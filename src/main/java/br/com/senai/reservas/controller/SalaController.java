package br.com.senai.reservas.controller;

import br.com.senai.reservas.dto.SalaRequestDTO;
import br.com.senai.reservas.dto.SalaResponseDTO;
import br.com.senai.reservas.service.SalaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/salas")
public class SalaController {

    private final SalaService salaService;

    public SalaController(SalaService salaService) {
        this.salaService = salaService;
    }

    @PostMapping
    public ResponseEntity<SalaResponseDTO> cadastrar(@RequestBody @Valid SalaRequestDTO request) {
        SalaResponseDTO criada = salaService.cadastrar(request);
        return ResponseEntity.created(URI.create("/salas/" + criada.getId())).body(criada);   // 201 + Location
    }

    @GetMapping
    public List<SalaResponseDTO> listar() {
        return salaService.listar();                                                       // 200, [] se vazio
    }

    @GetMapping("/{id}")
    public SalaResponseDTO buscarPorId(@PathVariable Long id) {
        return salaService.buscarPorId(id);                                                // 200 ou 404
    }
}
