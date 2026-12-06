package br.com.senai.reservas.controller;

import br.com.senai.reservas.dto.StatusResponseDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatusController {

    @GetMapping("/status")
    public StatusResponseDTO status() {
        return new StatusResponseDTO("online");
    }
}
