package br.com.produtos.presentation.web.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record MovimentoManualRequest(

        @NotNull(message = "Mês é obrigatório")
        @Min(value = 1, message = "Mês deve ser entre 1 e 12")
        @Max(value = 12, message = "Mês deve ser entre 1 e 12")
        Integer mes,

        @NotNull(message = "Ano é obrigatório")
        @Min(value = 2000, message = "Ano deve ser a partir de 2000")
        @Max(value = 2100, message = "Ano deve ser até 2100")
        Integer ano,

        @NotBlank(message = "Código do produto é obrigatório")
        @Size(min = 4, max = 4, message = "Código do produto deve ter 4 caracteres")
        @Pattern(regexp = "^[A-Z0-9]{4}$", message = "Código do produto deve conter apenas letras maiúsculas e números")
        String codigoProduto,

        @NotBlank(message = "Código COSIF é obrigatório")
        @Size(min = 3, max = 11, message = "Código COSIF deve ter entre 3 e  11 caracteres")
        @Pattern(regexp = "^[A-Z0-9]{11}$", message = "Código COSIF deve conter apenas letras maiúsculas e números")
        String codigoCosif,

        @NotNull(message = "Número do lançamento é obrigatório")
        @Positive(message = "Número do lançamento deve ser positivo")
        Long numeroLancamento,

        @NotBlank(message = "Descrição é obrigatória")
        @Size(min = 1, max = 50, message = "Descrição deve ter entre 1 e 50 caracteres")
        String descricao,

        @NotNull(message = "Valor é obrigatório")
        @Positive(message = "Valor deve ser maior que zero")
        @Digits(integer = 16, fraction = 2, message = "Valor deve ter no máximo 16 dígitos inteiros e 2 decimais")
        BigDecimal valor
) {
}
