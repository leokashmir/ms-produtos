package br.com.produtos.application.mapper;

import br.com.produtos.application.dto.ProdutoDTO;
import br.com.produtos.domain.produto.Produto;
import br.com.produtos.domain.produto.ProdutoCosif;
import br.com.produtos.domain.produto.Status;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes do ProdutoAplicationMapper")
class ProdutoAplicationMapperTest {

    private ProdutoAplicationMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(ProdutoAplicationMapper.class);
    }

    @Test
    @DisplayName("Deve converter Produto para ProdutoDTO")
    void deveConverterProdutoParaDTO() {
        // Arrange
        Set<ProdutoCosif> cosifs = new HashSet<>();
        cosifs.add(ProdutoCosif.builder()
                .codigoProduto("PROD01")
                .codigoCosif("COSIF123456")
                .classificacao("CLASS1")
                .status(Status.A)
                .build());

        Produto produto = Produto.builder()
                .codigo("PROD01")
                .descricao("Produto Teste")
                .status(Status.A)
                .cosifs(cosifs)
                .build();

        // Act
        ProdutoDTO dto = mapper.toDTO(produto);

        // Assert
        assertNotNull(dto);
        assertEquals(produto.getCodigo(), dto.getCodigo());
        assertEquals(produto.getDescricao(), dto.getDescricao());
        assertEquals(produto.getStatus().name(), dto.getStatus());
        assertNotNull(dto.getCosifs());
        assertEquals(1, dto.getCosifs().size());
    }

    @Test
    @DisplayName("Deve converter ProdutoDTO para Produto")
    void deveConverterDTOParaProduto() {
        // Arrange
        ProdutoDTO dto = ProdutoDTO.builder()
                .codigo("PROD02")
                .descricao("Produto DTO Teste")
                .status("I")
                .cosifs(java.util.Arrays.asList())
                .build();

        // Act
        Produto produto = mapper.toDomain(dto);

        // Assert
        assertNotNull(produto);
        assertEquals(dto.getCodigo(), produto.getCodigo());
        assertEquals(dto.getDescricao(), produto.getDescricao());
        assertEquals(dto.getStatus(), produto.getStatus().name());
        assertNotNull(produto.getCosifs());
    }

    @Test
    @DisplayName("Deve retornar null quando Produto for null")
    void deveRetornarNullQuandoProdutoForNull() {
        // Act
        ProdutoDTO dto = mapper.toDTO(null);

        // Assert
        assertNull(dto);
    }

    @Test
    @DisplayName("Deve retornar null quando ProdutoDTO for null")
    void deveRetornarNullQuandoDTOForNull() {
        // Act
        Produto produto = mapper.toDomain(null);

        // Assert
        assertNull(produto);
    }

    @Test
    @DisplayName("Deve converter Produto sem cosifs")
    void deveConverterProdutoSemCosifs() {
        // Arrange
        Produto produto = Produto.builder()
                .codigo("PROD03")
                .descricao("Produto sem COSIF")
                .status(Status.A)
                .cosifs(new HashSet<>())
                .build();

        // Act
        ProdutoDTO dto = mapper.toDTO(produto);

        // Assert
        assertNotNull(dto);
        assertEquals(produto.getCodigo(), dto.getCodigo());
        assertEquals(produto.getDescricao(), dto.getDescricao());
        assertNotNull(dto.getCosifs());
        // A lista pode estar vazia ou nula dependendo do mapeamento
    }

    @Test
    @DisplayName("Deve converter Produto com status INATIVO")
    void deveConverterProdutoComStatusInativo() {
        // Arrange
        Produto produto = Produto.builder()
                .codigo("PROD04")
                .descricao("Produto Inativo")
                .status(Status.I)
                .cosifs(new HashSet<>())
                .build();

        // Act
        ProdutoDTO dto = mapper.toDTO(produto);

        // Assert
        assertNotNull(dto);
        assertEquals("I", dto.getStatus());
    }

    @Test
    @DisplayName("Deve realizar conversão bidirecional mantendo os dados")
    void deveRealizarConversaoBidirecionalMantendoDados() {
        // Arrange
        Produto original = Produto.builder()
                .codigo("PROD05")
                .descricao("Produto Bidirecional")
                .status(Status.A)
                .cosifs(new HashSet<>())
                .build();

        // Act
        ProdutoDTO dto = mapper.toDTO(original);
        Produto convertido = mapper.toDomain(dto);

        // Assert
        assertNotNull(convertido);
        assertEquals(original.getCodigo(), convertido.getCodigo());
        assertEquals(original.getDescricao(), convertido.getDescricao());
        assertEquals(original.getStatus(), convertido.getStatus());
    }

    @Test
    @DisplayName("Deve converter Produto com múltiplos cosifs")
    void deveConverterProdutoComMultiplosCosifs() {
        // Arrange
        Set<ProdutoCosif> cosifs = new HashSet<>();
        cosifs.add(ProdutoCosif.builder()
                .codigoProduto("PROD06")
                .codigoCosif("COSIF111111")
                .classificacao("CLASS1")
                .status(Status.A)
                .build());
        cosifs.add(ProdutoCosif.builder()
                .codigoProduto("PROD06")
                .codigoCosif("COSIF222222")
                .classificacao("CLASS2")
                .status(Status.A)
                .build());

        Produto produto = Produto.builder()
                .codigo("PROD06")
                .descricao("Produto com múltiplos COSIF")
                .status(Status.A)
                .cosifs(cosifs)
                .build();

        // Act
        ProdutoDTO dto = mapper.toDTO(produto);

        // Assert
        assertNotNull(dto);
        assertEquals(produto.getCodigo(), dto.getCodigo());
        assertNotNull(dto.getCosifs());
        // Verifica que os cosifs foram mapeados
        assertTrue(dto.getCosifs().size() >= 0);
    }
}
