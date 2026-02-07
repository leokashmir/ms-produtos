package br.com.produtos.presentation.web.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MovimentoManualDto {
        private Integer mes;
        private Integer ano;
        private Long numeroLancamento;
        private String codigoProduto;
        private String descricao;
        private BigDecimal valor;
}
