package br.com.produtos.presentation.web.mapper;

import br.com.produtos.application.dto.MovimentoManualDTO;
import br.com.produtos.presentation.web.dto.response.MovimentoManualResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MovimentoManualWebMapper {
        MovimentoManualResponse toResponse(MovimentoManualDTO movimentoManualDTO);
}
