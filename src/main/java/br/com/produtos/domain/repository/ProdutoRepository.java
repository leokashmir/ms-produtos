package br.com.produtos.domain.repository;

import br.com.produtos.domain.Produto;

import java.util.List;
import java.util.Optional;

public interface ProdutoRepository {

        Optional<Produto> buscarPorCodigo(String codigo);
        List<Produto> buscarTodos();
        List<Produto> buscarPorStatus(String status);
        Produto salvar(Produto produto);
        void deletar(String codigo);
        boolean existe(String codigo);
}
