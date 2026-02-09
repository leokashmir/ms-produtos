package br.com.produtos.domain.produto.repository;

import br.com.produtos.domain.produto.ProdutoCosif;

import java.util.List;
import java.util.Optional;

public interface ProdutoCosifInterface {
        List<ProdutoCosif> buscar();
        ProdutoCosif salvar(ProdutoCosif produtoCosif);
        void deletar(String produtoCodigo, String cosifCodigo);
        ProdutoCosif buscar(String produtoCodigo, String cosifCodigo);
        boolean buscarPorCodigoProdutoECodigoCosif(String codProduto, String codigoCosif);
        List<ProdutoCosif> buscarPorCodigoProduto(String codigoProduto);
}
