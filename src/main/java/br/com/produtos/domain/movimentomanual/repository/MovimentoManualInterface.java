package br.com.produtos.domain.movimentomanual.repository;

import br.com.produtos.domain.movimentomanual.MovimentoManual;

import java.util.List;


public interface MovimentoManualInterface {
        List<MovimentoManual> buscarTodos();
        MovimentoManual salvar(MovimentoManual movimento);
        MovimentoManual buscarPorAnoMes(Integer ano, Integer mes);
        void excluirMovimentoManual(Integer ano, Integer mes, Long numeroLancamento, String codigoProduto, String codigoCosif);
}
