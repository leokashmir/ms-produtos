package br.com.produtos.presentation.web.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MovimentoManualResponse {

        private Integer mes;
        private Integer ano;
        private String codigoProduto;
        private String descricaoProduto;
        private Long numeroLancamento;
        private String descricao;
        private BigDecimal valor;
}
