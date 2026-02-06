package br.com.produtos.infrastructure.persistence.jpa;

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class ProdutoCosifId implements Serializable {

        private String codigoProduto;
        private String codigoCosif;
}
