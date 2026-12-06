package br.com.senai.reservas.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public class ReservaRequestDTO {

    @NotBlank(message = "O nome do responsável é obrigatório")
    private String responsavel;

    @NotBlank(message = "O e-mail do responsável é obrigatório")
    @Email(message = "O e-mail do responsável é inválido")
    private String emailResponsavel;

    @NotNull(message = "A quantidade de participantes é obrigatória")
    @Positive(message = "A quantidade de participantes deve ser maior que zero")
    private Integer quantidadeParticipantes;

    @NotNull(message = "A data e hora de início são obrigatórias")
    private LocalDateTime dataHoraInicio;

    @NotNull(message = "A data e hora de término são obrigatórias")
    private LocalDateTime dataHoraFim;

    @NotBlank(message = "A finalidade é obrigatória")
    private String finalidade;

    @NotNull(message = "A sala é obrigatória")
    private Long salaId;

    // Validação cruzada entre dois campos. Se algum for nulo, o @NotNull já reclama.
    @JsonIgnore
    @AssertTrue(message = "O início deve ser anterior ao término")
    public boolean isPeriodoValido() {
        if (dataHoraInicio == null || dataHoraFim == null) {
            return true;
        }
        return dataHoraInicio.isBefore(dataHoraFim);
    }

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

    public Long getSalaId() { return salaId; }
    public void setSalaId(Long salaId) { this.salaId = salaId; }
}
