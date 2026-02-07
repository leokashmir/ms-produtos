package br.com.produtos.infrastructure.persistence.jpa;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "PRODUTO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProdutoEntity {

        @Id
        @Column(name = "COD_PRODUTO", length = 4, nullable = false)
        private String codigo;

        @Column(name = "DES_PRODUTO", length = 30, nullable = false)
        private String descricao;

        @Column(name = "STA_STATUS", length = 1,nullable = false)
        private char status;
}
