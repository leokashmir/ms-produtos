package br.com.produtos.domain.produto.exceptions;

import lombok.Getter;

@Getter
public class CosifNaoEncontradoException extends RuntimeException {
        private final String codigoCosif;

        public CosifNaoEncontradoException(String codigoCosif) {
                super("COSIF não encontrado: " + codigoCosif);
                this.codigoCosif = codigoCosif;
        }
}