package br.com.senai.reservas.dto;

public class StatusResponseDTO {

    private String status;

    public StatusResponseDTO() {
    }

    public StatusResponseDTO(String status) {
        this.status = status;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
