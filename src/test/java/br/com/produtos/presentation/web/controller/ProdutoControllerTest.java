package br.com.produtos.presentation.web.controller;

import br.com.produtos.application.command.ProdutoCommand;
import br.com.produtos.application.dto.ProdutoDTO;
import br.com.produtos.application.services.ProdutoService;
import br.com.produtos.presentation.web.dto.request.ProdutoRequest;
import br.com.produtos.presentation.web.dto.response.ProdutoResponse;
import br.com.produtos.presentation.web.mapper.ProdutoWebMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do ProdutoController")
class ProdutoControllerTest {

    @Mock
    private ProdutoService produtoService;

    @Mock
    private ProdutoWebMapper produtoWebMapper;

    @InjectMocks
    private ProdutoController produtoController;

    private ProdutoRequest request;
    private ProdutoDTO produtoDTO;
    private ProdutoResponse response;

    @BeforeEach
    void setUp() {
        request = new ProdutoRequest(
                "Produto Teste Descrição",
                "A"
        );

        produtoDTO = ProdutoDTO.builder()
                .codigo("PR01")
                .descricao("Produto Teste Descrição")
                .status("A")
                .cosifs(Arrays.asList())
                .build();

        response = new ProdutoResponse(
                "PR01",
                "Produto Teste Descrição",
                "A",
                Arrays.asList()
        );
    }

    @Test
    @DisplayName("Deve criar produto com sucesso")
    void deveCriarProdutoComSucesso() {
        // Arrange
        when(produtoService.criarProduto(any(ProdutoCommand.class))).thenReturn(produtoDTO);
        when(produtoWebMapper.toResponse(any(ProdutoDTO.class))).thenReturn(response);

        // Act
        ResponseEntity<ProdutoResponse> resultado = produtoController.criar(request);

        // Assert
        assertNotNull(resultado);
        assertEquals(HttpStatus.CREATED, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertEquals("PR01", resultado.getBody().codigo());
        assertEquals("Produto Teste Descrição", resultado.getBody().descricao());
        assertEquals("A", resultado.getBody().status());

        verify(produtoService, times(1)).criarProduto(any(ProdutoCommand.class));
        verify(produtoWebMapper, times(1)).toResponse(any(ProdutoDTO.class));
    }

    @Test
    @DisplayName("Deve listar produtos com sucesso")
    void deveListarProdutosComSucesso() {
        // Arrange
        ProdutoDTO produtoDTO2 = ProdutoDTO.builder()
                .codigo("PR02")
                .descricao("Produto Teste 2 Descrição")
                .status("I")
                .cosifs(Arrays.asList())
                .build();

        ProdutoResponse response2 = new ProdutoResponse(
                "PR02",
                "Produto Teste 2 Descrição",
                "I",
                Arrays.asList()
        );

        List<ProdutoDTO> dtos = Arrays.asList(produtoDTO, produtoDTO2);

        when(produtoService.listarProdutos()).thenReturn(dtos);
        when(produtoWebMapper.toResponse(produtoDTO)).thenReturn(response);
        when(produtoWebMapper.toResponse(produtoDTO2)).thenReturn(response2);

        // Act
        ResponseEntity<List<ProdutoResponse>> resultado = produtoController.listar();

        // Assert
        assertNotNull(resultado);
        assertEquals(HttpStatus.OK, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertEquals(2, resultado.getBody().size());
        assertEquals("PR01", resultado.getBody().get(0).codigo());
        assertEquals("PR02", resultado.getBody().get(1).codigo());

        verify(produtoService, times(1)).listarProdutos();
        verify(produtoWebMapper, times(2)).toResponse(any(ProdutoDTO.class));
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando não houver produtos")
    void deveRetornarListaVaziaQuandoNaoHouverProdutos() {
        // Arrange
        when(produtoService.listarProdutos()).thenReturn(Arrays.asList());

        // Act
        ResponseEntity<List<ProdutoResponse>> resultado = produtoController.listar();

        // Assert
        assertNotNull(resultado);
        assertEquals(HttpStatus.OK, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertTrue(resultado.getBody().isEmpty());

        verify(produtoService, times(1)).listarProdutos();
        verify(produtoWebMapper, never()).toResponse(any(ProdutoDTO.class));
    }

    @Test
    @DisplayName("Deve buscar produto por código com sucesso")
    void deveBuscarProdutoPorCodigoComSucesso() {
        // Arrange
        when(produtoService.buscarProdutoCodigo("PR01")).thenReturn(produtoDTO);
        when(produtoWebMapper.toResponse(produtoDTO)).thenReturn(response);

        // Act
        ResponseEntity<ProdutoResponse> resultado = produtoController.buscar("PR01");

        // Assert
        assertNotNull(resultado);
        assertEquals(HttpStatus.OK, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertEquals("PR01", resultado.getBody().codigo());
        assertEquals("Produto Teste Descrição", resultado.getBody().descricao());

        verify(produtoService, times(1)).buscarProdutoCodigo("PR01");
        verify(produtoWebMapper, times(1)).toResponse(produtoDTO);
    }

    @Test
    @DisplayName("Deve lançar exceção quando produto não for encontrado")
    void deveLancarExcecaoQuandoProdutoNaoForEncontrado() {
        // Arrange
        when(produtoService.buscarProdutoCodigo("PR99")).thenThrow(new NoSuchElementException("Produto não encontrado"));

        // Act & Assert
        assertThrows(NoSuchElementException.class, () -> {
            produtoController.buscar("PR99");
        });

        verify(produtoService, times(1)).buscarProdutoCodigo("PR99");
        verify(produtoWebMapper, never()).toResponse(any(ProdutoDTO.class));
    }

    @Test
    @DisplayName("Deve atualizar produto com sucesso")
    void deveAtualizarProdutoComSucesso() {
        // Arrange
        ProdutoRequest requestAtualizado = new ProdutoRequest(
                "Produto Atualizado Descrição",
                "I"
        );

        ProdutoDTO produtoDTOAtualizado = ProdutoDTO.builder()
                .codigo("PR01")
                .descricao("Produto Atualizado Descrição")
                .status("I")
                .cosifs(Arrays.asList())
                .build();

        ProdutoResponse responseAtualizado = new ProdutoResponse(
                "PR01",
                "Produto Atualizado Descrição",
                "I",
                Arrays.asList()
        );

        when(produtoService.atualizarProduto(eq("PR01"), any(ProdutoCommand.class)))
                .thenReturn(produtoDTOAtualizado);
        when(produtoWebMapper.toResponse(produtoDTOAtualizado)).thenReturn(responseAtualizado);

        // Act
        ResponseEntity<ProdutoResponse> resultado = produtoController.atualizar("PR01", requestAtualizado);

        // Assert
        assertNotNull(resultado);
        assertEquals(HttpStatus.OK, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertEquals("PR01", resultado.getBody().codigo());
        assertEquals("Produto Atualizado Descrição", resultado.getBody().descricao());
        assertEquals("I", resultado.getBody().status());

        verify(produtoService, times(1)).atualizarProduto(eq("PR01"), any(ProdutoCommand.class));
        verify(produtoWebMapper, times(1)).toResponse(produtoDTOAtualizado);
    }

    @Test
    @DisplayName("Deve lançar exceção ao atualizar produto inexistente")
    void deveLancarExcecaoAoAtualizarProdutoInexistente() {
        // Arrange
        when(produtoService.atualizarProduto(eq("PR99"), any(ProdutoCommand.class)))
                .thenThrow(new NoSuchElementException("Produto não encontrado"));

        // Act & Assert
        assertThrows(NoSuchElementException.class, () -> {
            produtoController.atualizar("PR99", request);
        });

        verify(produtoService, times(1)).atualizarProduto(eq("PR99"), any(ProdutoCommand.class));
        verify(produtoWebMapper, never()).toResponse(any(ProdutoDTO.class));
    }
}
