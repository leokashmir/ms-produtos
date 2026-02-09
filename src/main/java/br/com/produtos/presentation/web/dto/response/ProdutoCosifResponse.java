package br.com.produtos.presentation.web.dto.response;

public record ProdutoCosifResponse(
        String codigoProduto,
        String codigoCosif,
        String codigoClassificacao,
        String status

) {}