package br.com.produtos.presentation.web.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProdutoRequest(
        @NotBlank(message = "Descrição do produto é obrigatório")
        @Size(min = 10, max = 30, message = "Descricao do produto deve ter entre 10 e 30 caracteres")
        String descricaoProduto,

        @NotBlank(message = "Descrição é obrigatória")
        @Size(min = 1, max = 1, message = "Status deve ter entre 1  caracteres")
        String status
) {
}
