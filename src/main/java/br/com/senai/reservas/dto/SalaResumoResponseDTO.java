package br.com.senai.reservas.dto;

import br.com.senai.reservas.model.Sala;

/** Sala aninhada dentro da resposta de uma reserva (sem capacidade/ativa). */
public class SalaResumoResponseDTO {

    private Long id;
    private String nome;
    private String localizacao;

    public static SalaResumoResponseDTO de(Sala sala) {
        SalaResumoResponseDTO response = new SalaResumoResponseDTO();
        response.setId(sala.getId());
        response.setNome(sala.getNome());
        response.setLocalizacao(sala.getLocalizacao());
        return response;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
}
