package br.com.produtos.domain.movimentomanual;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of = {"ano", "mes", "numeroLancamento"})
public class MovimentoManual {

        private  Integer mes;
        private  Integer ano;
        private  Long numeroLancamento;
        private  String codigoProduto;
        private  String codigoCosif;
        private  String descricao;
        private  String descricaoProduto;
        private LocalDateTime dataMovimento;
        private  String usuario;
        private  BigDecimal valor;
}