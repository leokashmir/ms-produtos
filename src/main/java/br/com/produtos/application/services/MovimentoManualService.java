package br.com.produtos.application.services;

import br.com.produtos.application.command.MovimentoManualCommand;
import br.com.produtos.application.dto.MovimentoManualDTO;
import br.com.produtos.application.mapper.MovimentoManualAplicationMapper;
import br.com.produtos.domain.movimentomanual.MovimentoManual;
import br.com.produtos.domain.movimentomanual.repository.MovimentoManualInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MovimentoManualService {

        private final MovimentoManualInterface movimentoManualInterface;
        private final MovimentoManualAplicationMapper movimentoManualAplicationMapper;

        public MovimentoManualDTO incluirMovimentoManual(MovimentoManualCommand command) {

                MovimentoManual movimentoManual = MovimentoManual.builder()
                        .mes(command.mes())
                        .ano(command.ano())
                        .numeroLancamento(command.numeroLancamento())
                        .codigoProduto(command.codigoProduto())
                        .codigoCosif(command.codigoCosif())
                        .descricao(command.descricao())
                        .dataMovimento(LocalDate.now())
                        .usuario("SYSTEM")
                        .valor(command.valor())
                        .build();


                MovimentoManual movimentoSalvo = movimentoManualInterface.salvar(movimentoManual);

                return movimentoManualAplicationMapper.toDTO(movimentoSalvo);
        }

        public List<MovimentoManualDTO> listarMovimentosManuais() {

                List<MovimentoManual> movimentos = movimentoManualInterface.buscar();
                return movimentos.stream()
                        .map(movimentoManualAplicationMapper::toDTO)
                        .toList();
        }
}
