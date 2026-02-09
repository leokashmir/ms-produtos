package br.com.produtos.domain.produto.repository;

import br.com.produtos.domain.produto.Produto;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Repository
public interface ProdutoInterface {

        Produto salvar(Produto produto);
        List<Produto> listar();
        Optional<Produto> buscarPorCodigo(String codigo);
        Produto atualizarProduto(Produto produto);
        void deletar(String codigo);
        Optional<List<Produto>> buscarProdutoPorListaDeCodigos(Set<String> codigos);
}
