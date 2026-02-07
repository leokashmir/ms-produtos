package br.com.produtos.domain.produto.exceptions;

import lombok.Getter;

@Getter
public class MovimentoInvalidoException extends RuntimeException {
        private final String motivo;

        public MovimentoInvalidoException(String motivo) {
                super("Movimento inválido: " + motivo);
                this.motivo = motivo;
        }
}