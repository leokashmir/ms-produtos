package br.com.produtos.presentation.web.controller;

import br.com.produtos.application.command.MovimentoManualCommand;
import br.com.produtos.application.dto.MovimentoManualDTO;
import br.com.produtos.application.services.MovimentoManualService;
import br.com.produtos.presentation.web.dto.request.MovimentoManualRequest;
import br.com.produtos.presentation.web.dto.response.MovimentoManualResponse;
import br.com.produtos.presentation.web.mapper.MovimentoManualWebMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do MovimentoManualController")
class MovimentoManualControllerTest {

    @Mock
    private MovimentoManualService movimentoManualService;

    @Mock
    private MovimentoManualWebMapper movimentoManualWebMapper;

    @InjectMocks
    private MovimentoManualController movimentoManualController;

    private MovimentoManualRequest request;
    private MovimentoManualDTO movimentoManualDTO;
    private MovimentoManualResponse response;

    @BeforeEach
    void setUp() {
        request = new MovimentoManualRequest(
                12,
                2024,
                "PROD",
                "COSIF123456",
                1001L,
                "Descrição do movimento manual",
                new BigDecimal("1500.50")
        );

        movimentoManualDTO = MovimentoManualDTO.builder()
                .mes(12)
                .ano(2024)
                .numeroLancamento(1001L)
                .codigoProduto("PROD")
                .descricaoProduto("Produto Teste")
                .descricao("Descrição do movimento manual")
                .valor(new BigDecimal("1500.50"))
                .build();

        response = MovimentoManualResponse.builder()
                .mes(12)
                .ano(2024)
                .numeroLancamento(1001L)
                .codigoProduto("PROD")
                .descricaoProduto("Produto Teste")
                .descricao("Descrição do movimento manual")
                .valor(new BigDecimal("1500.50"))
                .build();
    }

    @Test
    @DisplayName("Deve incluir movimento manual com sucesso")
    void deveIncluirMovimentoManualComSucesso() {
        // Arrange
        when(movimentoManualService.incluirMovimentoManual(any(MovimentoManualCommand.class)))
                .thenReturn(movimentoManualDTO);
        when(movimentoManualWebMapper.toResponse(any(MovimentoManualDTO.class)))
                .thenReturn(response);

        // Act
        ResponseEntity<MovimentoManualResponse> resultado = movimentoManualController.incluirMovimentoManual(request);

        // Assert
        assertNotNull(resultado);
        assertEquals(HttpStatus.CREATED, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertEquals(12, resultado.getBody().getMes());
        assertEquals(2024, resultado.getBody().getAno());
        assertEquals(1001L, resultado.getBody().getNumeroLancamento());
        assertEquals("PROD", resultado.getBody().getCodigoProduto());
        assertEquals("Produto Teste", resultado.getBody().getDescricaoProduto());
        assertEquals("Descrição do movimento manual", resultado.getBody().getDescricao());
        assertEquals(new BigDecimal("1500.50"), resultado.getBody().getValor());

        verify(movimentoManualService, times(1)).incluirMovimentoManual(any(MovimentoManualCommand.class));
        verify(movimentoManualWebMapper, times(1)).toResponse(any(MovimentoManualDTO.class));
    }



    @Test
    @DisplayName("Deve listar movimentos manuais com sucesso")
    void deveListarMovimentosManuaisComSucesso() {
        // Arrange
        MovimentoManualDTO dto2 = MovimentoManualDTO.builder()
                .mes(11)
                .ano(2024)
                .numeroLancamento(1002L)
                .codigoProduto("PRD2")
                .descricaoProduto("Produto Teste 2")
                .descricao("Descrição do movimento 2")
                .valor(new BigDecimal("2500.75"))
                .build();

        MovimentoManualResponse response2 = MovimentoManualResponse.builder()
                .mes(11)
                .ano(2024)
                .numeroLancamento(1002L)
                .codigoProduto("PRD2")
                .descricaoProduto("Produto Teste 2")
                .descricao("Descrição do movimento 2")
                .valor(new BigDecimal("2500.75"))
                .build();

        List<MovimentoManualDTO> dtos = Arrays.asList(movimentoManualDTO, dto2);

        when(movimentoManualService.listarMovimentosManuais()).thenReturn(dtos);
        when(movimentoManualWebMapper.toResponse(movimentoManualDTO)).thenReturn(response);
        when(movimentoManualWebMapper.toResponse(dto2)).thenReturn(response2);

        // Act
        ResponseEntity<List<MovimentoManualResponse>> resultado = movimentoManualController.listarMovimentosManuais();

        // Assert
        assertNotNull(resultado);
        assertEquals(HttpStatus.OK, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertEquals(2, resultado.getBody().size());
        assertEquals(12, resultado.getBody().get(0).getMes());
        assertEquals("PROD", resultado.getBody().get(0).getCodigoProduto());
        assertEquals(11, resultado.getBody().get(1).getMes());
        assertEquals("PRD2", resultado.getBody().get(1).getCodigoProduto());

        verify(movimentoManualService, times(1)).listarMovimentosManuais();
        verify(movimentoManualWebMapper, times(2)).toResponse(any(MovimentoManualDTO.class));
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando não houver movimentos manuais")
    void deveRetornarListaVaziaQuandoNaoHouverMovimentosManuais() {
        // Arrange
        when(movimentoManualService.listarMovimentosManuais()).thenReturn(Arrays.asList());

        // Act
        ResponseEntity<List<MovimentoManualResponse>> resultado = movimentoManualController.listarMovimentosManuais();

        // Assert
        assertNotNull(resultado);
        assertEquals(HttpStatus.OK, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertTrue(resultado.getBody().isEmpty());

        verify(movimentoManualService, times(1)).listarMovimentosManuais();
        verify(movimentoManualWebMapper, never()).toResponse(any(MovimentoManualDTO.class));
    }
}
