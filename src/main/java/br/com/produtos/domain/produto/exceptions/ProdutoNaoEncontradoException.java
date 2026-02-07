package br.com.produtos.domain.produto.exceptions;


import lombok.Getter;

@Getter
public class ProdutoNaoEncontradoException extends RuntimeException {
        private final String codigoProduto;

        public ProdutoNaoEncontradoException(String codigoProduto) {
                super("Produto não encontrado: " + codigoProduto);
                this.codigoProduto = codigoProduto;
        }
}