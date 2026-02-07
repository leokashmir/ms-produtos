package br.com.produtos.presentation.web.dto.response;

import java.util.List;

public record ProdutoResponse(
        String codigo,
        String descricao,
        String status,
        List<ProdutoCosifResponse> cosifs
) {}