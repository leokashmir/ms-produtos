package br.com.produtos.domain.produto;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(of = {"codigoProduto", "codigoCosif"})
public class ProdutoCosif {

        private  String codigoProduto;
        private  String codigoCosif;
        private  String classificacao;
        private  Status status;

}