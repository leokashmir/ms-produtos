package br.com.produtos.infrastructure.persistence.jpa;

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class MovimentoManualId implements Serializable {

        private Integer mes;
        private Integer ano;
        private Long numeroLancamento;
}
