package br.com.produtos.infrastructure.persistence.jpa;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "MOVIMENTO_MANUAL")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@IdClass(MovimentoManualId.class)
public class MovimentoManualEntity {

        @Id
        @Column(name = "DAT_MES", nullable = false)
        private Integer mes;
        @Id
        @Column(name = "DAT_ANO", nullable = false)
        private Integer ano;
        @Id
        @Column(name = "NUM_LANCAMENTO", nullable = false)
        private Long numeroLancamento;
        @Id
        @Column(name = "COD_PRODUTO", length = 4, nullable = false)
        private String codigoProduto;
        @Id
        @Column(name = "COD_COSIF", length = 11, nullable = false)
        private String codigoCosif;

        @Column(name = "DES_DESCRICAO", length = 50, nullable = false)
        private String descricao;

        @Column(name = "DAT_MOVIMENTO", nullable = false )
        private LocalDateTime dataMovimento;

        @Column(name = "COD_USUARIO", length = 15, nullable = false)
        private String usuario;

        @Column(name = "VAL_VALOR", precision = 18, scale = 2, nullable = false)
        private BigDecimal valor;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumns({
                @JoinColumn(name = "COD_PRODUTO", referencedColumnName = "COD_PRODUTO", insertable = false, updatable = false),
                @JoinColumn(name = "COD_COSIF", referencedColumnName = "COD_COSIF", insertable = false, updatable = false)
        })
        private ProdutoCosifEntity produtoCosif;
}
