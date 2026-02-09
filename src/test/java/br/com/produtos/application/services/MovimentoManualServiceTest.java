package br.com.produtos.application.services;

import br.com.produtos.application.command.MovimentoManualCommand;
import br.com.produtos.application.dto.MovimentoManualDTO;
import br.com.produtos.application.mapper.MovimentoManualAplicationMapper;
import br.com.produtos.domain.movimentomanual.MovimentoManual;
import br.com.produtos.domain.movimentomanual.repository.MovimentoManualInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do MovimentoManualService")
class MovimentoManualServiceTest {

    @Mock
    private MovimentoManualInterface movimentoManualInterface;

    @Mock
    private MovimentoManualAplicationMapper movimentoManualAplicationMapper;

    @InjectMocks
    private MovimentoManualService movimentoManualService;

    private MovimentoManualCommand movimentoManualCommand;
    private MovimentoManual movimentoManual;
    private MovimentoManualDTO movimentoManualDTO;

    @BeforeEach
    void setUp() {
        movimentoManualCommand = new MovimentoManualCommand(
                12,
                2024,
                1001L,
                "PR01",
                "COSIF001",
                "Movimento Manual Teste",
                new BigDecimal("1500.00")
        );

        movimentoManual = MovimentoManual.builder()
                .mes(12)
                .ano(2024)
                .numeroLancamento(1001L)
                .codigoProduto("PR01")
                .codigoCosif("COSIF001")
                .descricao("Movimento Manual Teste")
                .dataMovimento(LocalDateTime.now())
                .usuario("SYSTEM")
                .valor(new BigDecimal("1500.00"))
                .build();

        movimentoManualDTO = MovimentoManualDTO.builder()
                .mes(12)
                .ano(2024)
                .numeroLancamento(1001L)
                .codigoProduto("PR01")
                .descricaoProduto("Produto Teste")
                .descricao("Movimento Manual Teste")
                .valor(new BigDecimal("1500.00"))
                .build();
    }

    @Test
    @DisplayName("Deve incluir movimento manual com sucesso")
    void deveIncluirMovimentoManualComSucesso() {
        // Arrange
        when(movimentoManualInterface.salvar(any(MovimentoManual.class))).thenReturn(movimentoManual);
        when(movimentoManualAplicationMapper.toDTO(any(MovimentoManual.class))).thenReturn(movimentoManualDTO);

        // Act
        MovimentoManualDTO resultado = movimentoManualService.incluirMovimentoManual(movimentoManualCommand);

        // Assert
        assertNotNull(resultado);
        assertEquals(12, resultado.getMes());
        assertEquals(2024, resultado.getAno());
        assertEquals(1001L, resultado.getNumeroLancamento());
        assertEquals("PR01", resultado.getCodigoProduto());
        assertEquals("Movimento Manual Teste", resultado.getDescricao());
        assertEquals(new BigDecimal("1500.00"), resultado.getValor());

        verify(movimentoManualInterface, times(1)).salvar(any(MovimentoManual.class));
        verify(movimentoManualAplicationMapper, times(1)).toDTO(any(MovimentoManual.class));
    }

    @Test
    @DisplayName("Deve criar movimento manual com data atual e usuário SYSTEM")
    void deveCriarMovimentoManualComDataAtualEUsuarioSystem() {
        // Arrange
        ArgumentCaptor<MovimentoManual> movimentoCaptor = ArgumentCaptor.forClass(MovimentoManual.class);
        when(movimentoManualInterface.salvar(any(MovimentoManual.class))).thenReturn(movimentoManual);
        when(movimentoManualAplicationMapper.toDTO(any(MovimentoManual.class))).thenReturn(movimentoManualDTO);

        // Act
        movimentoManualService.incluirMovimentoManual(movimentoManualCommand);

        // Assert
        verify(movimentoManualInterface).salvar(movimentoCaptor.capture());
        MovimentoManual movimentoCapturado = movimentoCaptor.getValue();

        assertNotNull(movimentoCapturado);
        assertEquals(LocalDate.now(), movimentoCapturado.getDataMovimento());
        assertEquals("SYSTEM", movimentoCapturado.getUsuario());
        assertEquals(12, movimentoCapturado.getMes());
        assertEquals(2024, movimentoCapturado.getAno());
        assertEquals(1001L, movimentoCapturado.getNumeroLancamento());
        assertEquals("PR01", movimentoCapturado.getCodigoProduto());
        assertEquals("COSIF001", movimentoCapturado.getCodigoCosif());
        assertEquals("Movimento Manual Teste", movimentoCapturado.getDescricao());
        assertEquals(new BigDecimal("1500.00"), movimentoCapturado.getValor());
    }

    @Test
    @DisplayName("Deve incluir movimento manual com todos os campos do command")
    void deveIncluirMovimentoManualComTodosCamposDoCommand() {
        // Arrange
        ArgumentCaptor<MovimentoManual> movimentoCaptor = ArgumentCaptor.forClass(MovimentoManual.class);
        when(movimentoManualInterface.salvar(any(MovimentoManual.class))).thenReturn(movimentoManual);
        when(movimentoManualAplicationMapper.toDTO(any(MovimentoManual.class))).thenReturn(movimentoManualDTO);

        // Act
        movimentoManualService.incluirMovimentoManual(movimentoManualCommand);

        // Assert
        verify(movimentoManualInterface).salvar(movimentoCaptor.capture());
        MovimentoManual movimentoCapturado = movimentoCaptor.getValue();

        assertEquals(movimentoManualCommand.mes(), movimentoCapturado.getMes());
        assertEquals(movimentoManualCommand.ano(), movimentoCapturado.getAno());
        assertEquals(movimentoManualCommand.numeroLancamento(), movimentoCapturado.getNumeroLancamento());
        assertEquals(movimentoManualCommand.codigoProduto(), movimentoCapturado.getCodigoProduto());
        assertEquals(movimentoManualCommand.codigoCosif(), movimentoCapturado.getCodigoCosif());
        assertEquals(movimentoManualCommand.descricao(), movimentoCapturado.getDescricao());
        assertEquals(movimentoManualCommand.valor(), movimentoCapturado.getValor());
    }

    @Test
    @DisplayName("Deve listar movimentos manuais com sucesso")
    void deveListarMovimentosManuaisComSucesso() {
        // Arrange
        MovimentoManual movimento2 = MovimentoManual.builder()
                .mes(11)
                .ano(2024)
                .numeroLancamento(1002L)
                .codigoProduto("PR02")
                .codigoCosif("COSIF002")
                .descricao("Movimento Manual Teste 2")
                .dataMovimento(LocalDateTime.now())
                .usuario("SYSTEM")
                .valor(new BigDecimal("2500.00"))
                .build();

        MovimentoManualDTO movimentoDTO2 = MovimentoManualDTO.builder()
                .mes(11)
                .ano(2024)
                .numeroLancamento(1002L)
                .codigoProduto("PR02")
                .descricaoProduto("Produto Teste 2")
                .descricao("Movimento Manual Teste 2")
                .valor(new BigDecimal("2500.00"))
                .build();

        List<MovimentoManual> movimentos = Arrays.asList(movimentoManual, movimento2);

        when(movimentoManualInterface.buscarTodos()).thenReturn(movimentos);
        when(movimentoManualAplicationMapper.toDTO(movimentoManual)).thenReturn(movimentoManualDTO);
        when(movimentoManualAplicationMapper.toDTO(movimento2)).thenReturn(movimentoDTO2);

        // Act
        List<MovimentoManualDTO> resultado = movimentoManualService.listarMovimentosManuais();

        // Assert
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals(12, resultado.get(0).getMes());
        assertEquals(1001L, resultado.get(0).getNumeroLancamento());
        assertEquals(11, resultado.get(1).getMes());
        assertEquals(1002L, resultado.get(1).getNumeroLancamento());

        verify(movimentoManualInterface, times(1)).buscarTodos();
        verify(movimentoManualAplicationMapper, times(2)).toDTO(any(MovimentoManual.class));
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando não houver movimentos manuais")
    void deveRetornarListaVaziaQuandoNaoHouverMovimentosManuais() {
        // Arrange
        when(movimentoManualInterface.buscarTodos()).thenReturn(Arrays.asList());

        // Act
        List<MovimentoManualDTO> resultado = movimentoManualService.listarMovimentosManuais();

        // Assert
        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());

        verify(movimentoManualInterface, times(1)).buscarTodos();
        verify(movimentoManualAplicationMapper, never()).toDTO(any(MovimentoManual.class));
    }

    @Test
    @DisplayName("Deve incluir movimento manual com valor zero")
    void deveIncluirMovimentoManualComValorZero() {
        // Arrange
        MovimentoManualCommand commandValorZero = new MovimentoManualCommand(
                12,
                2024,
                1003L,
                "PR03",
                "COSIF003",
                "Movimento com valor zero",
                BigDecimal.ZERO
        );

        MovimentoManual movimentoValorZero = MovimentoManual.builder()
                .mes(12)
                .ano(2024)
                .numeroLancamento(1003L)
                .codigoProduto("PR03")
                .codigoCosif("COSIF003")
                .descricao("Movimento com valor zero")
                .dataMovimento(LocalDateTime.now())
                .usuario("SYSTEM")
                .valor(BigDecimal.ZERO)
                .build();

        MovimentoManualDTO movimentoDTOValorZero = MovimentoManualDTO.builder()
                .mes(12)
                .ano(2024)
                .numeroLancamento(1003L)
                .codigoProduto("PR03")
                .descricao("Movimento com valor zero")
                .valor(BigDecimal.ZERO)
                .build();

        when(movimentoManualInterface.salvar(any(MovimentoManual.class))).thenReturn(movimentoValorZero);
        when(movimentoManualAplicationMapper.toDTO(any(MovimentoManual.class))).thenReturn(movimentoDTOValorZero);

        // Act
        MovimentoManualDTO resultado = movimentoManualService.incluirMovimentoManual(commandValorZero);

        // Assert
        assertNotNull(resultado);
        assertEquals(BigDecimal.ZERO, resultado.getValor());

        verify(movimentoManualInterface, times(1)).salvar(any(MovimentoManual.class));
        verify(movimentoManualAplicationMapper, times(1)).toDTO(any(MovimentoManual.class));
    }

    @Test
    @DisplayName("Deve incluir movimento manual com valor negativo")
    void deveIncluirMovimentoManualComValorNegativo() {
        // Arrange
        MovimentoManualCommand commandValorNegativo = new MovimentoManualCommand(
                12,
                2024,
                1004L,
                "PR04",
                "COSIF004",
                "Movimento com valor negativo",
                new BigDecimal("-500.00")
        );

        MovimentoManual movimentoValorNegativo = MovimentoManual.builder()
                .mes(12)
                .ano(2024)
                .numeroLancamento(1004L)
                .codigoProduto("PR04")
                .codigoCosif("COSIF004")
                .descricao("Movimento com valor negativo")
                .dataMovimento(LocalDateTime.now())
                .usuario("SYSTEM")
                .valor(new BigDecimal("-500.00"))
                .build();

        MovimentoManualDTO movimentoDTOValorNegativo = MovimentoManualDTO.builder()
                .mes(12)
                .ano(2024)
                .numeroLancamento(1004L)
                .codigoProduto("PR04")
                .descricao("Movimento com valor negativo")
                .valor(new BigDecimal("-500.00"))
                .build();

        when(movimentoManualInterface.salvar(any(MovimentoManual.class))).thenReturn(movimentoValorNegativo);
        when(movimentoManualAplicationMapper.toDTO(any(MovimentoManual.class))).thenReturn(movimentoDTOValorNegativo);

        // Act
        MovimentoManualDTO resultado = movimentoManualService.incluirMovimentoManual(commandValorNegativo);

        // Assert
        assertNotNull(resultado);
        assertEquals(new BigDecimal("-500.00"), resultado.getValor());

        verify(movimentoManualInterface, times(1)).salvar(any(MovimentoManual.class));
        verify(movimentoManualAplicationMapper, times(1)).toDTO(any(MovimentoManual.class));
    }
}
