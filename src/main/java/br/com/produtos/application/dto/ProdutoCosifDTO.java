package br.com.produtos.application.dto;

import br.com.produtos.domain.produto.Status;
import br.com.produtos.infrastructure.persistence.jpa.ProdutoEntity;
import lombok.*;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProdutoCosifDTO {

        private  String codigoProduto;
        private  String codigoCosif;
        private  String classificacao;
        private  Status status;
        private ProdutoEntity produto;
}
