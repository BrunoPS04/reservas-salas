package br.com.senai.reservas.dto;

import br.com.senai.reservas.model.Reserva;
import br.com.senai.reservas.model.StatusReserva;

public class CancelamentoResponseDTO {

    private Long id;
    private String responsavel;
    private StatusReserva status;

    public static CancelamentoResponseDTO de(Reserva reserva) {
        CancelamentoResponseDTO response = new CancelamentoResponseDTO();
        response.setId(reserva.getId());
        response.setResponsavel(reserva.getResponsavel());
        response.setStatus(reserva.getStatus());
        return response;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }

    public StatusReserva getStatus() { return status; }
    public void setStatus(StatusReserva status) { this.status = status; }
}
