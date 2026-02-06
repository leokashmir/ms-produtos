package br.com.produtos.domain.repository;

import br.com.produtos.domain.MovimentoManual;

import java.util.List;
import java.util.Optional;

public interface MovimentoManualRepository {
        Optional<MovimentoManual> buscarPorId(Integer mes, Integer ano, Long numeroLancamento);
        List<MovimentoManual> buscarPorPeriodo(Integer mes, Integer ano);
        List<MovimentoManual> buscarPorProdutoEPeriodo(String produtoCodigo, String periodo);
        Long obterProximoNumeroLancamento(Integer mes, Integer ano);
        MovimentoManual salvar(MovimentoManual movimento);
        void deletar(Integer mes, Integer ano, Long numeroLancamento);
}
