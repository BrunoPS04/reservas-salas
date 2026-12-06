package br.com.senai.reservas.exception;

/** Conflito com o estado atual dos dados (horário ocupado, status inválido para a operação). Vira HTTP 409. */
public class ConflitoException extends RuntimeException {
    public ConflitoException(String mensagem) {
        super(mensagem);
    }
}
