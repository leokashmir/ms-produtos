package br.com.produtos.application.mapper;

import br.com.produtos.application.dto.ProdutoCosifDTO;
import br.com.produtos.domain.produto.ProdutoCosif;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProdutoCosifAplicationMapper {
        ProdutoCosifDTO toDTO(ProdutoCosif produtoCosif);
        ProdutoCosif toDomain(ProdutoCosifDTO produtoCosifDTO);

}
