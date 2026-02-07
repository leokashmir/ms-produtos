package br.com.produtos.infrastructure.persistence.mapper;

import br.com.produtos.domain.produto.Produto;
import br.com.produtos.domain.produto.Status;
import br.com.produtos.infrastructure.persistence.jpa.ProdutoEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProdutoMapper {
        Produto toDomain(ProdutoEntity entity);
        ProdutoEntity toEntity(Produto produto);

        default Status map(char value) {
                return Status.valueOf(String.valueOf(value));
        }

        default char map(Status status) {
                return status.name().charAt(0);
        }
}
