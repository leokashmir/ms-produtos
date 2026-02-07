package br.com.produtos.domain.movimentomanual.repository;

import br.com.produtos.domain.movimentomanual.MovimentoManual;

import java.util.List;


public interface MovimentoManualInterface {
        List<MovimentoManual> buscar();
        MovimentoManual salvar(MovimentoManual movimento);
}
