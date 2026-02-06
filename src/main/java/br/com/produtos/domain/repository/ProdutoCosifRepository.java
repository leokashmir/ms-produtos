package br.com.produtos.domain.repository;

import br.com.produtos.domain.ProdutoCosif;

import java.util.List;
import java.util.Optional;

public interface ProdutoCosifRepository {
        Optional<ProdutoCosif> buscarPorCodigo(String produtoCodigo, String cosifCodigo);
        List<ProdutoCosif> buscarPorProduto(String produtoCodigo);
        List<ProdutoCosif> buscarCosifAtivosPorProduto(String produtoCodigo);
        ProdutoCosif salvar(ProdutoCosif produtoCosif);
}
