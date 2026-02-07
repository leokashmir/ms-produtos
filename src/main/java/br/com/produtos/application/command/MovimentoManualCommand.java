package br.com.produtos.application.command;

import java.math.BigDecimal;

public record MovimentoManualCommand(

        Integer mes,
        Integer ano,
        Long numeroLancamento,
        String codigoProduto,
        String codigoCosif,
        String descricao,
        BigDecimal valor) {

}
