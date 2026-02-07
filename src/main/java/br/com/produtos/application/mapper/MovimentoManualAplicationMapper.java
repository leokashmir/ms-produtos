package br.com.produtos.application.mapper;

import br.com.produtos.application.dto.MovimentoManualDTO;
import br.com.produtos.domain.movimentomanual.MovimentoManual;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MovimentoManualAplicationMapper {
        MovimentoManualDTO toDTO(MovimentoManual movimentoManual);
        MovimentoManual toDomain(MovimentoManualDTO movimentoManualDTO);

}
