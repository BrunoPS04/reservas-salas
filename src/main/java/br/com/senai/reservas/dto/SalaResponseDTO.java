package br.com.senai.reservas.dto;

import br.com.senai.reservas.model.Sala;

public class SalaResponseDTO {

    private Long id;
    private String nome;
    private String localizacao;
    private Integer capacidade;
    private boolean ativa;

    // Converte a entidade no DTO de resposta
    public static SalaResponseDTO de(Sala sala) {
        SalaResponseDTO response = new SalaResponseDTO();
        response.setId(sala.getId());
        response.setNome(sala.getNome());
        response.setLocalizacao(sala.getLocalizacao());
        response.setCapacidade(sala.getCapacidade());
        response.setAtiva(sala.isAtiva());
        return response;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    public Integer getCapacidade() { return capacidade; }
    public void setCapacidade(Integer capacidade) { this.capacidade = capacidade; }

    public boolean isAtiva() { return ativa; }
    public void setAtiva(boolean ativa) { this.ativa = ativa; }
}
