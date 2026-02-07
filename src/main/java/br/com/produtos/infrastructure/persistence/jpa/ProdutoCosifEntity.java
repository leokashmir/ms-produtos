package br.com.produtos.infrastructure.persistence.jpa;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "PRODUTO_COSIF")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@IdClass(ProdutoCosifId.class)
public class ProdutoCosifEntity {

        @Id
        @Column(name = "COD_PRODUTO", length = 4, nullable = false)
        private String codigoProduto;

        @Id
        @Column(name = "COD_COSIF", length = 11, nullable = false)
        private String codigoCosif;

        @Column(name = "COD_CLASSIFICACAO", length = 6, nullable = false)
        private String classificacao;

        @Column(name = "STA_STATUS", length = 1, nullable = false)
        private char status;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "COD_PRODUTO", insertable = false, updatable = false)
        private ProdutoEntity produto;
}
