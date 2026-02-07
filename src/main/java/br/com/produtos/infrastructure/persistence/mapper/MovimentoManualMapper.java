package br.com.produtos.infrastructure.persistence.mapper;

import br.com.produtos.domain.movimentomanual.MovimentoManual;
import br.com.produtos.infrastructure.persistence.jpa.MovimentoManualEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MovimentoManualMapper {
        MovimentoManual toDomain(MovimentoManualEntity movimentoManual);
        MovimentoManualEntity toEntity(MovimentoManual movimento);
}
