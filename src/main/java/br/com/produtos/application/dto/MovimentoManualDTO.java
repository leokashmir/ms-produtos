package br.com.produtos.application.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;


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
        private LocalDate dataMovimento;
        private String usuario;
        private String codigoCosif;
        private BigDecimal valor;
}
