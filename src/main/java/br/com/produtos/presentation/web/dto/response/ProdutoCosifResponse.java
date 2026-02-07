package br.com.produtos.presentation.web.dto.response;

public record ProdutoCosifResponse(
        String codigoCosif,
        String codigoClassificacao,
        String status,
        boolean possuiMovimentos
) {}