package br.com.produtos.presentation.web.mapper;

import br.com.produtos.application.dto.ProdutoDTO;
import br.com.produtos.presentation.web.dto.response.ProdutoResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProdutoWebMapper {
        ProdutoResponse toResponse(ProdutoDTO produtoDTO);
}