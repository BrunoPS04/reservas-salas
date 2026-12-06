package br.com.senai.reservas.dto;

import br.com.senai.reservas.model.Reserva;
import br.com.senai.reservas.model.StatusReserva;

import java.time.LocalDateTime;

public class ReservaResponseDTO {

    private Long id;
    private String responsavel;
    private String emailResponsavel;
    private Integer quantidadeParticipantes;
    private LocalDateTime dataHoraInicio;
    private LocalDateTime dataHoraFim;
    private String finalidade;
    private StatusReserva status;
    private SalaResumoResponseDTO sala;

    public static ReservaResponseDTO de(Reserva reserva) {
        ReservaResponseDTO response = new ReservaResponseDTO();
        response.setId(reserva.getId());
        response.setResponsavel(reserva.getResponsavel());
        response.setEmailResponsavel(reserva.getEmailResponsavel());
        response.setQuantidadeParticipantes(reserva.getQuantidadeParticipantes());
        response.setDataHoraInicio(reserva.getDataHoraInicio());
        response.setDataHoraFim(reserva.getDataHoraFim());
        response.setFinalidade(reserva.getFinalidade());
        response.setStatus(reserva.getStatus());
        response.setSala(SalaResumoResponseDTO.de(reserva.getSala()));
        return response;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }

    public String getEmailResponsavel() { return emailResponsavel; }
    public void setEmailResponsavel(String emailResponsavel) { this.emailResponsavel = emailResponsavel; }

    public Integer getQuantidadeParticipantes() { return quantidadeParticipantes; }
    public void setQuantidadeParticipantes(Integer quantidadeParticipantes) { this.quantidadeParticipantes = quantidadeParticipantes; }

    public LocalDateTime getDataHoraInicio() { return dataHoraInicio; }
    public void setDataHoraInicio(LocalDateTime dataHoraInicio) { this.dataHoraInicio = dataHoraInicio; }

    public LocalDateTime getDataHoraFim() { return dataHoraFim; }
    public void setDataHoraFim(LocalDateTime dataHoraFim) { this.dataHoraFim = dataHoraFim; }

    public String getFinalidade() { return finalidade; }
    public void setFinalidade(String finalidade) { this.finalidade = finalidade; }

    public StatusReserva getStatus() { return status; }
    public void setStatus(StatusReserva status) { this.status = status; }

    public SalaResumoResponseDTO getSala() { return sala; }
    public void setSala(SalaResumoResponseDTO sala) { this.sala = sala; }
}
