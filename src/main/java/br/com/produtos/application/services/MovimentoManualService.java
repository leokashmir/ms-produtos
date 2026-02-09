package br.com.produtos.application.services;

import br.com.produtos.application.command.MovimentoManualCommand;
import br.com.produtos.application.dto.MovimentoManualDTO;
import br.com.produtos.application.dto.ProdutoCosifDTO;
import br.com.produtos.application.dto.ProdutoDTO;
import br.com.produtos.application.mapper.MovimentoManualAplicationMapper;
import br.com.produtos.domain.movimentomanual.MovimentoManual;
import br.com.produtos.domain.movimentomanual.repository.MovimentoManualInterface;
import br.com.produtos.domain.produto.Status;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MovimentoManualService {

        private final MovimentoManualInterface movimentoManualInterface;
        private final MovimentoManualAplicationMapper movimentoManualAplicationMapper;
        private final ProdutoService produtoService;
        private final ProdutoCosifService cosifService;

        public MovimentoManualDTO incluirMovimentoManual(MovimentoManualCommand command) {

                MovimentoManual ultimoMovimentoAnoMes = movimentoManualInterface.buscarPorAnoMes(command.ano(), command.mes());
                Long numeroLancamento = ultimoMovimentoAnoMes != null
                        ? ultimoMovimentoAnoMes.getNumeroLancamento() + 1
                        : 1L;

                MovimentoManual movimentoManual = MovimentoManual.builder()
                        .mes(command.mes())
                        .ano(command.ano())
                        .numeroLancamento(numeroLancamento)
                        .codigoProduto(command.codigoProduto())
                        .codigoCosif(command.codigoCosif())
                        .descricao(command.descricao())
                        .dataMovimento(LocalDateTime.now())
                        .usuario("TESTE")
                        .valor(command.valor())
                        .build();

                verificarCosifExistente(command.codigoProduto(), command.codigoCosif());
                MovimentoManual movimentoSalvo = movimentoManualInterface.salvar(movimentoManual);

                return movimentoManualAplicationMapper.toDTO(movimentoSalvo);
        }

        public List<MovimentoManualDTO> listarMovimentosManuais() {

                List<MovimentoManual> movimentos = movimentoManualInterface.buscarTodos();
                Set<String> codigos = movimentos.stream()
                        .map(MovimentoManual::getCodigoProduto)
                        .collect(Collectors.toSet());

                Map<String, String> produtosPorCodigo =
                        produtoService.buscarProdutoPorListaDeCodigos(codigos)
                                .stream()
                                .collect(Collectors.toMap(
                                        ProdutoDTO::getCodigo,
                                        ProdutoDTO::getDescricao
                                ));
                movimentos.forEach(movimento ->
                        movimento.setDescricaoProduto(
                                produtosPorCodigo.get(movimento.getCodigoProduto())
                        )
                );

                return movimentos.stream()
                        .map(movimentoManualAplicationMapper::toDTO)
                        .toList();

        }

        private void verificarCosifExistente(String codProduto, String codigoCosif) {
            var cosifExistente = cosifService.buscarPorCodigoProdutoECodigoCosif(codProduto, codigoCosif);
            if (!cosifExistente) {
                var classificacao = ThreadLocalRandom.current().nextInt(100000, 999999);

                cosifService.criarProdutoCosif(ProdutoCosifDTO.builder()
                        .codigoProduto(codProduto)
                        .codigoCosif(codigoCosif)
                        .classificacao(String.valueOf(classificacao))
                        .status(Status.A)
                        .build());
            }
        }

        public void excluirMovimentoManual(Integer ano, Integer mes, Long numeroLancamento, String codigoProduto, String codigoCosif) {
                movimentoManualInterface.excluirMovimentoManual(ano, mes, numeroLancamento, codigoProduto, codigoCosif);
        }
}
