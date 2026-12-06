package br.com.senai.reservas.dto;

import java.util.List;

public class ErroResponseDTO {

    private int status;
    private String mensagem;
    private List<String> detalhes;

    public ErroResponseDTO() {
    }

    public ErroResponseDTO(int status, String mensagem, List<String> detalhes) {
        this.status = status;
        this.mensagem = mensagem;
        this.detalhes = detalhes;
    }

    public static ErroResponseDTO de(int status, String mensagem) {
        return new ErroResponseDTO(status, mensagem, List.of());
    }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }

    public List<String> getDetalhes() { return detalhes; }
    public void setDetalhes(List<String> detalhes) { this.detalhes = detalhes; }
}
