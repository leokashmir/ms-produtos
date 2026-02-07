package br.com.produtos.domain.produto;

import lombok.*;

import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = "codigo")
public class Produto {

        private  String codigo;
        private  String descricao;
        private  Status status;
        private  Set<ProdutoCosif> cosifs;

}
