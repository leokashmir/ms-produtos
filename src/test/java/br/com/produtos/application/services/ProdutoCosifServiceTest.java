package br.com.produtos.application.services;

import br.com.produtos.application.dto.ProdutoCosifDTO;
import br.com.produtos.application.mapper.ProdutoCosifAplicationMapper;
import br.com.produtos.domain.produto.ProdutoCosif;
import br.com.produtos.domain.produto.Status;
import br.com.produtos.domain.produto.repository.ProdutoCosifInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes do ProdutoCosifService")
class ProdutoCosifServiceTest {

    @Mock
    private ProdutoCosifInterface produtoCosifInterface;

    @Mock
    private ProdutoCosifAplicationMapper produtoCosifAplicationMapper;

    @InjectMocks
    private ProdutoCosifService produtoCosifService;

    private ProdutoCosifDTO produtoCosifDTO;
    private ProdutoCosif produtoCosif;

    @BeforeEach
    void setUp() {
        produtoCosifDTO = ProdutoCosifDTO.builder()
                .codigoProduto("PR01")
                .codigoCosif("1.1.1.00.00")
                .classificacao("ATIVO")
                .status(Status.A)
                .build();

        produtoCosif = ProdutoCosif.builder()
                .codigoProduto("PR01")
                .codigoCosif("1.1.1.00.00")
                .classificacao("ATIVO")
                .status(Status.A)
                .build();
    }

    @Test
    @DisplayName("Deve criar produto COSIF com sucesso")
    void deveCriarProdutoCosifComSucesso() {
        // Arrange
        when(produtoCosifAplicationMapper.toDomain(produtoCosifDTO)).thenReturn(produtoCosif);
        when(produtoCosifInterface.salvar(any(ProdutoCosif.class))).thenReturn(produtoCosif);
        when(produtoCosifAplicationMapper.toDTO(produtoCosif)).thenReturn(produtoCosifDTO);

        // Act
        ProdutoCosifDTO resultado = produtoCosifService.criarProdutoCosif(produtoCosifDTO);

        // Assert
        assertNotNull(resultado);
        assertEquals("PR01", resultado.getCodigoProduto());
        assertEquals("1.1.1.00.00", resultado.getCodigoCosif());
        assertEquals("ATIVO", resultado.getClassificacao());
        assertEquals(Status.A, resultado.getStatus());

        verify(produtoCosifAplicationMapper, times(1)).toDomain(produtoCosifDTO);
        verify(produtoCosifInterface, times(1)).salvar(any(ProdutoCosif.class));
        verify(produtoCosifAplicationMapper, times(1)).toDTO(produtoCosif);
    }

    @Test
    @DisplayName("Deve atualizar produto COSIF com sucesso")
    void deveAtualizarProdutoCosifComSucesso() {
        // Arrange
        ProdutoCosifDTO dtoAtualizado = ProdutoCosifDTO.builder()
                .codigoProduto("PR01")
                .codigoCosif("1.1.1.00.00")
                .classificacao("PASSIVO")
                .status(Status.I)
                .build();

        ProdutoCosif cosifExistente = ProdutoCosif.builder()
                .codigoProduto("PR01")
                .codigoCosif("1.1.1.00.00")
                .classificacao("ATIVO")
                .status(Status.A)
                .build();

        ProdutoCosif cosifAtualizado = ProdutoCosif.builder()
                .codigoProduto("PR01")
                .codigoCosif("1.1.1.00.00")
                .classificacao("ATIVO")
                .status(Status.A)
                .build();

        when(produtoCosifAplicationMapper.toDomain(dtoAtualizado)).thenReturn(cosifAtualizado);
        when(produtoCosifInterface.buscar("PR01", "1.1.1.00.00")).thenReturn(cosifExistente);
        when(produtoCosifInterface.salvar(any(ProdutoCosif.class))).thenReturn(cosifAtualizado);
        when(produtoCosifAplicationMapper.toDTO(cosifAtualizado)).thenReturn(dtoAtualizado);

        // Act
        ProdutoCosifDTO resultado = produtoCosifService.atualizarProdutoCosif("PR01", "1.1.1.00.00", dtoAtualizado);

        // Assert
        assertNotNull(resultado);
        assertEquals("PR01", resultado.getCodigoProduto());
        assertEquals("1.1.1.00.00", resultado.getCodigoCosif());

        verify(produtoCosifInterface, times(1)).buscar("PR01", "1.1.1.00.00");
        verify(produtoCosifInterface, times(1)).salvar(any(ProdutoCosif.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao atualizar produto COSIF inexistente")
    void deveLancarExcecaoAoAtualizarProdutoCosifInexistente() {
        // Arrange
        when(produtoCosifAplicationMapper.toDomain(produtoCosifDTO)).thenReturn(produtoCosif);
        when(produtoCosifInterface.buscar("PR99", "9.9.9.99.99")).thenReturn(null);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> {
            produtoCosifService.atualizarProdutoCosif("PR99", "9.9.9.99.99", produtoCosifDTO);
        });

        verify(produtoCosifInterface, times(1)).buscar("PR99", "9.9.9.99.99");
        verify(produtoCosifInterface, never()).salvar(any(ProdutoCosif.class));
    }

    @Test
    @DisplayName("Deve listar todos os produtos COSIF com sucesso")
    void deveListarTodosProdutosCosifComSucesso() {
        // Arrange
        ProdutoCosif cosif2 = ProdutoCosif.builder()
                .codigoProduto("PR02")
                .codigoCosif("2.2.2.00.00")
                .classificacao("PASSIVO")
                .status(Status.I)
                .build();

        List<ProdutoCosif> produtosCosif = Arrays.asList(produtoCosif, cosif2);

        when(produtoCosifInterface.buscar()).thenReturn(produtosCosif);

        // Act
        List<ProdutoCosifDTO> resultado = produtoCosifService.listarProdutosCosif();

        // Assert
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("PR01", resultado.get(0).getCodigoProduto());
        assertEquals("PR02", resultado.get(1).getCodigoProduto());

        verify(produtoCosifInterface, times(1)).buscar();
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando não houver produtos COSIF")
    void deveRetornarListaVaziaQuandoNaoHouverProdutosCosif() {
        // Arrange
        when(produtoCosifInterface.buscar()).thenReturn(Arrays.asList());

        // Act
        List<ProdutoCosifDTO> resultado = produtoCosifService.listarProdutosCosif();

        // Assert
        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());

        verify(produtoCosifInterface, times(1)).buscar();
    }

    @Test
    @DisplayName("Deve deletar produto COSIF com sucesso")
    void deveDeletarProdutoCosifComSucesso() {
        // Arrange
        doNothing().when(produtoCosifInterface).deletar("PR01", "1.1.1.00.00");

        // Act
        produtoCosifService.deletarProdutoCosif("PR01", "1.1.1.00.00");

        // Assert
        verify(produtoCosifInterface, times(1)).deletar("PR01", "1.1.1.00.00");
    }

    @Test
    @DisplayName("Deve propagar exceção ao deletar produto COSIF inexistente")
    void devePropagarExcecaoAoDeletarProdutoCosifInexistente() {
        // Arrange
        doThrow(new RuntimeException("ProdutoCosif não encontrado"))
                .when(produtoCosifInterface).deletar("PR99", "9.9.9.99.99");

        // Act & Assert
        assertThrows(RuntimeException.class, () -> {
            produtoCosifService.deletarProdutoCosif("PR99", "9.9.9.99.99");
        });

        verify(produtoCosifInterface, times(1)).deletar("PR99", "9.9.9.99.99");
    }
}
