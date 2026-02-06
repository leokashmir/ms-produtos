package br.com.produtos.presentation.web.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DataDto {
        List<MovimentoManualDto> movimentoManual;
}
