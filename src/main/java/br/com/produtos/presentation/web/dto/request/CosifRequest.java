package br.com.produtos.presentation.web.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CosifRequest(
        @NotBlank @Size(min = 11, max = 11)
        String codigoCosif,
        @NotBlank @Size(min = 6, max = 6)
        String codigoClassificacao
) {}
