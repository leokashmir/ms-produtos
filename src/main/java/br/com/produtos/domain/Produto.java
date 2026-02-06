package br.com.produtos.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "codigo")
public class Produto {

        private final String codigo;
        private final String descricao;
        private final Status status;
        private final Set<ProdutoCosif> cosifs;

        public boolean ativo() {
                return Status.ATIVO.equals(status);
        }
}
