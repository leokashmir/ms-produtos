package br.com.produtos.application.dto;

import lombok.*;

import java.math.BigDecimal;


@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MovimentoManualDTO {

        private Integer mes;
        private Integer ano;
        private Long numeroLancamento;
        private String codigoProduto;
        private String descricaoProduto;
        private String descricao;
        private BigDecimal valor;
}
