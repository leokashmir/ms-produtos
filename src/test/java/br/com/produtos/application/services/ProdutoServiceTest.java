package br.com.produtos.application.services;

import br.com.produtos.application.command.ProdutoCommand;
import br.com.produtos.application.dto.ProdutoDTO;
import br.com.produtos.application.mapper.ProdutoAplicationMapper;
import br.com.produtos.domain.produto.Produto;
import br.com.produtos.domain.produto.Status;
import br.com.produtos.domain.produto.repository.ProdutoInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do ProdutoService")
class ProdutoServiceTest {

    @Mock
    private ProdutoInterface produtoInterface;

    @Mock
    private ProdutoAplicationMapper produtoAplicationMapper;

    @InjectMocks
    private ProdutoService produtoService;

    private ProdutoCommand produtoCommand;
    private Produto produto;
    private ProdutoDTO produtoDTO;

    @BeforeEach
    void setUp() {
        produtoCommand = new ProdutoCommand("Produto Teste Descrição", "A");

        produto = Produto.builder()
                .codigo("PR01")
                .descricao("Produto Teste Descrição")
                .status(Status.A)
                .build();

        produtoDTO = ProdutoDTO.builder()
                .codigo("PR01")
                .descricao("Produto Teste Descrição")
                .status("A")
                .build();
    }

    @Test
    @DisplayName("Deve criar produto com sucesso")
    void deveCriarProdutoComSucesso() {
        // Arrange
        when(produtoInterface.buscarPorCodigo(anyString())).thenReturn(Optional.empty());
        when(produtoInterface.salvar(any(Produto.class))).thenReturn(produto);
        when(produtoAplicationMapper.toDTO(any(Produto.class))).thenReturn(produtoDTO);

        // Act
        ProdutoDTO resultado = produtoService.criarProduto(produtoCommand);

        // Assert
        assertNotNull(resultado);
        assertEquals("PR01", resultado.getCodigo());
        assertEquals("Produto Teste Descrição", resultado.getDescricao());
        assertEquals("A", resultado.getStatus());

        verify(produtoInterface, atLeastOnce()).buscarPorCodigo(anyString());
        verify(produtoInterface, times(1)).salvar(any(Produto.class));
        verify(produtoAplicationMapper, times(1)).toDTO(any(Produto.class));
    }

    @Test
    @DisplayName("Deve gerar código único para produto")
    void deveGerarCodigoUnicoProduto() {
        // Arrange
        when(produtoInterface.buscarPorCodigo(anyString()))
                .thenReturn(Optional.of(produto))  // Primeiro código já existe
                .thenReturn(Optional.empty());      // Segundo código está livre
        when(produtoInterface.salvar(any(Produto.class))).thenReturn(produto);
        when(produtoAplicationMapper.toDTO(any(Produto.class))).thenReturn(produtoDTO);

        // Act
        ProdutoDTO resultado = produtoService.criarProduto(produtoCommand);

        // Assert
        assertNotNull(resultado);
        verify(produtoInterface, atLeast(2)).buscarPorCodigo(anyString());
    }

    @Test
    @DisplayName("Deve atualizar produto com sucesso")
    void deveAtualizarProdutoComSucesso() {
        // Arrange
        ProdutoCommand commandAtualizado = new ProdutoCommand("Produto Atualizado Descrição", "I");
        Produto produtoAtualizado = Produto.builder()
                .codigo("PR01")
                .descricao("Produto Atualizado Descrição")
                .status(Status.I)
                .build();
        ProdutoDTO produtoDTOAtualizado = ProdutoDTO.builder()
                .codigo("PR01")
                .descricao("Produto Atualizado Descrição")
                .status("I")
                .build();

        when(produtoInterface.buscarPorCodigo("PR01")).thenReturn(Optional.of(produto));
        when(produtoInterface.atualizarProduto(any(Produto.class))).thenReturn(produtoAtualizado);
        when(produtoAplicationMapper.toDTO(any(Produto.class))).thenReturn(produtoDTOAtualizado);

        // Act
        ProdutoDTO resultado = produtoService.atualizarProduto("PR01", commandAtualizado);

        // Assert
        assertNotNull(resultado);
        assertEquals("PR01", resultado.getCodigo());
        assertEquals("Produto Atualizado Descrição", resultado.getDescricao());
        assertEquals("I", resultado.getStatus());

        verify(produtoInterface, times(1)).buscarPorCodigo("PR01");
        verify(produtoInterface, times(1)).atualizarProduto(any(Produto.class));
        verify(produtoAplicationMapper, times(1)).toDTO(any(Produto.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao atualizar produto inexistente")
    void deveLancarExcecaoAoAtualizarProdutoInexistente() {
        // Arrange
        when(produtoInterface.buscarPorCodigo("PR99")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(NoSuchElementException.class, () -> {
            produtoService.atualizarProduto("PR99", produtoCommand);
        });

        verify(produtoInterface, times(1)).buscarPorCodigo("PR99");
        verify(produtoInterface, never()).atualizarProduto(any(Produto.class));
        verify(produtoAplicationMapper, never()).toDTO(any(Produto.class));
    }

    @Test
    @DisplayName("Deve buscar produto por código com sucesso")
    void deveBuscarProdutoCodigoPorCodigoComSucesso() {
        // Arrange
        when(produtoInterface.buscarPorCodigo("PR01")).thenReturn(Optional.of(produto));
        when(produtoAplicationMapper.toDTO(produto)).thenReturn(produtoDTO);

        // Act
        ProdutoDTO resultado = produtoService.buscarProdutoCodigo("PR01");

        // Assert
        assertNotNull(resultado);
        assertEquals("PR01", resultado.getCodigo());
        assertEquals("Produto Teste Descrição", resultado.getDescricao());

        verify(produtoInterface, times(1)).buscarPorCodigo("PR01");
        verify(produtoAplicationMapper, times(1)).toDTO(produto);
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar produto inexistente")
    void deveLancarExcecaoAoBuscarProdutoCodigoInexistente() {
        // Arrange
        when(produtoInterface.buscarPorCodigo("PR99")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(NoSuchElementException.class, () -> {
            produtoService.buscarProdutoCodigo("PR99");
        });

        verify(produtoInterface, times(1)).buscarPorCodigo("PR99");
        verify(produtoAplicationMapper, never()).toDTO(any(Produto.class));
    }

    @Test
    @DisplayName("Deve listar todos os produtos com sucesso")
    void deveListarTodosProdutosComSucesso() {
        // Arrange
        Produto produto2 = Produto.builder()
                .codigo("PR02")
                .descricao("Produto Teste 2 Descrição")
                .status(Status.I)
                .build();

        ProdutoDTO produtoDTO2 = ProdutoDTO.builder()
                .codigo("PR02")
                .descricao("Produto Teste 2 Descrição")
                .status("I")
                .build();

        List<Produto> produtos = Arrays.asList(produto, produto2);

        when(produtoInterface.listar()).thenReturn(produtos);
        when(produtoAplicationMapper.toDTO(produto)).thenReturn(produtoDTO);
        when(produtoAplicationMapper.toDTO(produto2)).thenReturn(produtoDTO2);

        // Act
        List<ProdutoDTO> resultado = produtoService.listarProdutos();

        // Assert
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("PR01", resultado.get(0).getCodigo());
        assertEquals("PR02", resultado.get(1).getCodigo());

        verify(produtoInterface, times(1)).listar();
        verify(produtoAplicationMapper, times(2)).toDTO(any(Produto.class));
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando não houver produtos")
    void deveRetornarListaVaziaQuandoNaoHouverProdutos() {
        // Arrange
        when(produtoInterface.listar()).thenReturn(Arrays.asList());

        // Act
        List<ProdutoDTO> resultado = produtoService.listarProdutos();

        // Assert
        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());

        verify(produtoInterface, times(1)).listar();
        verify(produtoAplicationMapper, never()).toDTO(any(Produto.class));
    }
}
