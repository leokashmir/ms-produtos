package br.com.produtos.application.dto;

import br.com.produtos.presentation.web.dto.response.ProdutoCosifResponse;

import java.util.List;

import lombok.*;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProdutoDTO {
        private String codigo;
        private String descricao;
        private String status;
        private List<ProdutoCosifResponse> cosifs;
}
