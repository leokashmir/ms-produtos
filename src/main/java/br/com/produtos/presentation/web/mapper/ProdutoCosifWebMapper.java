package br.com.produtos.presentation.web.mapper;

import br.com.produtos.application.dto.ProdutoCosifDTO;
import br.com.produtos.presentation.web.dto.response.ProdutoCosifResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProdutoCosifWebMapper {
    @Mapping(target = "codigoProduto", source = "codigoProduto")
    @Mapping(target = "codigoCosif", source = "codigoCosif")
    @Mapping(target = "codigoClassificacao", source = "classificacao")
    @Mapping(target = "status", source = "status")
    ProdutoCosifResponse toResponse(ProdutoCosifDTO produtoCosifDTO);
}
