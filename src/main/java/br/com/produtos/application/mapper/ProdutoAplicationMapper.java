package br.com.produtos.application.mapper;

import br.com.produtos.application.dto.ProdutoDTO;
import br.com.produtos.domain.produto.Produto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProdutoAplicationMapper {
        ProdutoDTO toDTO(Produto produto);
        Produto toDomain(ProdutoDTO produtoDTO);

}
