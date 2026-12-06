package br.com.senai.reservas.exception;

/** Requisição bem formada, mas que viola uma regra de negócio. Vira HTTP 422. */
public class RegraNegocioException extends RuntimeException {
    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}
