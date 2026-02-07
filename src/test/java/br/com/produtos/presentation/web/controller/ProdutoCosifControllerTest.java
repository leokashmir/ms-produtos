package br.com.produtos.presentation.web.controller;

import br.com.produtos.application.dto.ProdutoCosifDTO;
import br.com.produtos.application.services.ProdutoCosifService;
import br.com.produtos.domain.produto.Status;
import br.com.produtos.presentation.web.dto.request.CosifRequest;
import br.com.produtos.presentation.web.dto.response.ProdutoCosifResponse;
import br.com.produtos.presentation.web.mapper.ProdutoCosifWebMapper;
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
@DisplayName("Testes do ProdutoCosifController")
class ProdutoCosifControllerTest {

    @Mock
    private ProdutoCosifService produtoCosifService;

    @Mock
    private ProdutoCosifWebMapper produtoCosifWebMapper;

    @InjectMocks
    private ProdutoCosifController produtoCosifController;

    private CosifRequest request;
    private ProdutoCosifDTO produtoCosifDTO;
    private ProdutoCosifResponse response;

    @BeforeEach
    void setUp() {
        request = new CosifRequest(
                "COSIF123456",
                "CLASS1"
        );

        produtoCosifDTO = ProdutoCosifDTO.builder()
                .codigoProduto("PROD")
                .codigoCosif("COSIF123456")
                .classificacao("CLASS1")
                .status(Status.A)
                .build();

        response = new ProdutoCosifResponse(
                "COSIF123456",
                "CLASS1",
                "A",
                false
        );
    }

    @Test
    @DisplayName("Deve criar produto COSIF com sucesso")
    void deveCriarProdutoCosifComSucesso() {
        // Arrange
        when(produtoCosifService.criarProdutoCosif(any(ProdutoCosifDTO.class)))
                .thenReturn(produtoCosifDTO);
        when(produtoCosifWebMapper.toResponse(any(ProdutoCosifDTO.class)))
                .thenReturn(response);

        // Act
        ResponseEntity<ProdutoCosifResponse> resultado = produtoCosifController.criar("PROD", request);

        // Assert
        assertNotNull(resultado);
        assertEquals(HttpStatus.CREATED, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertEquals("COSIF123456", resultado.getBody().codigoCosif());
        assertEquals("CLASS1", resultado.getBody().codigoClassificacao());
        assertEquals("A", resultado.getBody().status());
        assertFalse(resultado.getBody().possuiMovimentos());

        verify(produtoCosifService, times(1)).criarProdutoCosif(any(ProdutoCosifDTO.class));
        verify(produtoCosifWebMapper, times(1)).toResponse(any(ProdutoCosifDTO.class));
    }

    @Test
    @DisplayName("Deve listar produtos COSIF com sucesso")
    void deveListarProdutosCosifComSucesso() {
        // Arrange
        ProdutoCosifDTO dto2 = ProdutoCosifDTO.builder()
                .codigoProduto("PROD")
                .codigoCosif("COSIF789012")
                .classificacao("CLASS2")
                .status(Status.I)
                .build();

        ProdutoCosifResponse response2 = new ProdutoCosifResponse(
                "COSIF789012",
                "CLASS2",
                "I",
                true
        );

        List<ProdutoCosifDTO> dtos = Arrays.asList(produtoCosifDTO, dto2);

        when(produtoCosifService.listarProdutosCosif()).thenReturn(dtos);
        when(produtoCosifWebMapper.toResponse(produtoCosifDTO)).thenReturn(response);
        when(produtoCosifWebMapper.toResponse(dto2)).thenReturn(response2);

        // Act
        ResponseEntity<List<ProdutoCosifResponse>> resultado = produtoCosifController.buscar();

        // Assert
        assertNotNull(resultado);
        assertEquals(HttpStatus.OK, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertEquals(2, resultado.getBody().size());
        assertEquals("COSIF123456", resultado.getBody().get(0).codigoCosif());
        assertEquals("CLASS1", resultado.getBody().get(0).codigoClassificacao());
        assertEquals("COSIF789012", resultado.getBody().get(1).codigoCosif());

        verify(produtoCosifService, times(1)).listarProdutosCosif();
        verify(produtoCosifWebMapper, times(2)).toResponse(any(ProdutoCosifDTO.class));
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando não houver produtos COSIF")
    void deveRetornarListaVaziaQuandoNaoHouverProdutosCosif() {
        // Arrange
        when(produtoCosifService.listarProdutosCosif()).thenReturn(Arrays.asList());

        // Act
        ResponseEntity<List<ProdutoCosifResponse>> resultado = produtoCosifController.buscar();

        // Assert
        assertNotNull(resultado);
        assertEquals(HttpStatus.OK, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertTrue(resultado.getBody().isEmpty());

        verify(produtoCosifService, times(1)).listarProdutosCosif();
        verify(produtoCosifWebMapper, never()).toResponse(any(ProdutoCosifDTO.class));
    }

    @Test
    @DisplayName("Deve atualizar produto COSIF com sucesso")
    void deveAtualizarProdutoCosifComSucesso() {
        // Arrange
        CosifRequest requestAtualizado = new CosifRequest(
                "COSIF999999",
                "CLASS9"
        );

        ProdutoCosifDTO dtoAtualizado = ProdutoCosifDTO.builder()
                .codigoProduto("PROD")
                .codigoCosif("COSIF999999")
                .classificacao("CLASS9")
                .status(Status.A)
                .build();

        ProdutoCosifResponse responseAtualizado = new ProdutoCosifResponse(
                "COSIF999999",
                "CLASS9",
                "A",
                false
        );

        when(produtoCosifService.atualizarProdutoCosif(eq("PROD"), eq("COSIF123456"), any(ProdutoCosifDTO.class)))
                .thenReturn(dtoAtualizado);
        when(produtoCosifWebMapper.toResponse(dtoAtualizado)).thenReturn(responseAtualizado);

        // Act
        ResponseEntity<ProdutoCosifResponse> resultado = produtoCosifController.atualizar("PROD", "COSIF123456", requestAtualizado);

        // Assert
        assertNotNull(resultado);
        assertEquals(HttpStatus.OK, resultado.getStatusCode());
        assertNotNull(resultado.getBody());
        assertEquals("COSIF999999", resultado.getBody().codigoCosif());
        assertEquals("CLASS9", resultado.getBody().codigoClassificacao());
        assertEquals("A", resultado.getBody().status());

        verify(produtoCosifService, times(1))
                .atualizarProdutoCosif(eq("PROD"), eq("COSIF123456"), any(ProdutoCosifDTO.class));
        verify(produtoCosifWebMapper, times(1)).toResponse(dtoAtualizado);
    }

    @Test
    @DisplayName("Deve lançar exceção ao atualizar produto COSIF inexistente")
    void deveLancarExcecaoAoAtualizarProdutoCosifInexistente() {
        // Arrange
        when(produtoCosifService.atualizarProdutoCosif(eq("PROD"), eq("COSIF999999"), any(ProdutoCosifDTO.class)))
                .thenThrow(new NoSuchElementException("Produto COSIF não encontrado"));

        // Act & Assert
        assertThrows(NoSuchElementException.class, () -> {
            produtoCosifController.atualizar("PROD", "COSIF999999", request);
        });

        verify(produtoCosifService, times(1))
                .atualizarProdutoCosif(eq("PROD"), eq("COSIF999999"), any(ProdutoCosifDTO.class));
        verify(produtoCosifWebMapper, never()).toResponse(any(ProdutoCosifDTO.class));
    }

    @Test
    @DisplayName("Deve deletar produto COSIF com sucesso")
    void deveDeletarProdutoCosifComSucesso() {
        // Arrange
        doNothing().when(produtoCosifService).deletarProdutoCosif("PROD", "COSIF123456");

        // Act
        ResponseEntity<Void> resultado = produtoCosifController.deletar("PROD", "COSIF123456");

        // Assert
        assertNotNull(resultado);
        assertEquals(HttpStatus.NO_CONTENT, resultado.getStatusCode());

        verify(produtoCosifService, times(1)).deletarProdutoCosif("PROD", "COSIF123456");
    }

    @Test
    @DisplayName("Deve lançar exceção ao deletar produto COSIF inexistente")
    void deveLancarExcecaoAoDeletarProdutoCosifInexistente() {
        // Arrange
        doThrow(new NoSuchElementException("Produto COSIF não encontrado"))
                .when(produtoCosifService).deletarProdutoCosif("PROD", "COSIF999999");

        // Act & Assert
        assertThrows(NoSuchElementException.class, () -> {
            produtoCosifController.deletar("PROD", "COSIF999999");
        });

        verify(produtoCosifService, times(1)).deletarProdutoCosif("PROD", "COSIF999999");
    }
}
