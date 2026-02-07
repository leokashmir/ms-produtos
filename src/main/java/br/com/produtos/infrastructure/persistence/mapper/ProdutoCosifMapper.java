package br.com.produtos.infrastructure.persistence.mapper;

import br.com.produtos.domain.produto.ProdutoCosif;
import br.com.produtos.domain.produto.Status;
import br.com.produtos.infrastructure.persistence.jpa.ProdutoCosifEntity;
import org.mapstruct.Mapper;

import java.util.Objects;

@Mapper(componentModel = "spring")
public interface ProdutoCosifMapper {
        ProdutoCosif toDomain(ProdutoCosifEntity entity);
        ProdutoCosifEntity toEntity(ProdutoCosif produtoCosif);

        default Status map(char value) {
                return Status.valueOf(String.valueOf(value));
        }

        default char map(Status status) {
                return (Objects.nonNull(status) ? status.name().charAt(0) : ' ');
        }
}
