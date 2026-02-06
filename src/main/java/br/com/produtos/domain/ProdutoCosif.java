package br.com.produtos.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = {"codigoProduto", "codigoCosif"})
public class ProdutoCosif {

        private final String codigoProduto;
        private final String codigoCosif;
        private final String classificacao;
        private final Status status;

        public boolean ativo() {
                return Status.ATIVO.equals(status);
        }
}