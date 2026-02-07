package br.com.produtos.domain.movimentomanual;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = {"ano", "mes", "numeroLancamento"})
public class MovimentoManual {

        private final Integer mes;
        private final Integer ano;
        private final Long numeroLancamento;

        private final String codigoProduto;
        private final String codigoCosif;

        private final String descricao;
        private final LocalDate dataMovimento;
        private final String usuario;
        private final BigDecimal valor;
}