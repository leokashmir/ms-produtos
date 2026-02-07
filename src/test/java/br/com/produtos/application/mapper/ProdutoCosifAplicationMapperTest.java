package br.com.produtos.application.mapper;

import br.com.produtos.application.dto.ProdutoCosifDTO;
import br.com.produtos.domain.produto.ProdutoCosif;
import br.com.produtos.domain.produto.Status;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes do ProdutoCosifAplicationMapper")
class ProdutoCosifAplicationMapperTest {

    private ProdutoCosifAplicationMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(ProdutoCosifAplicationMapper.class);
    }

    @Test
    @DisplayName("Deve converter ProdutoCosif para ProdutoCosifDTO")
    void deveConverterProdutoCosifParaDTO() {
        // Arrange
        ProdutoCosif produtoCosif = ProdutoCosif.builder()
                .codigoProduto("PROD01")
                .codigoCosif("COSIF123456")
                .classificacao("CLASS1")
                .status(Status.A)
                .build();

        // Act
        ProdutoCosifDTO dto = mapper.toDTO(produtoCosif);

        // Assert
        assertNotNull(dto);
        assertEquals(produtoCosif.getCodigoProduto(), dto.getCodigoProduto());
        assertEquals(produtoCosif.getCodigoCosif(), dto.getCodigoCosif());
        assertEquals(produtoCosif.getClassificacao(), dto.getClassificacao());
        assertEquals(produtoCosif.getStatus(), dto.getStatus());
    }

    @Test
    @DisplayName("Deve converter ProdutoCosifDTO para ProdutoCosif")
    void deveConverterDTOParaProdutoCosif() {
        // Arrange
        ProdutoCosifDTO dto = ProdutoCosifDTO.builder()
                .codigoProduto("PROD02")
                .codigoCosif("COSIF789012")
                .classificacao("CLASS2")
                .status(Status.I)
                .build();

        // Act
        ProdutoCosif produtoCosif = mapper.toDomain(dto);

        // Assert
        assertNotNull(produtoCosif);
        assertEquals(dto.getCodigoProduto(), produtoCosif.getCodigoProduto());
        assertEquals(dto.getCodigoCosif(), produtoCosif.getCodigoCosif());
        assertEquals(dto.getClassificacao(), produtoCosif.getClassificacao());
        assertEquals(dto.getStatus(), produtoCosif.getStatus());
    }

    @Test
    @DisplayName("Deve retornar null quando ProdutoCosif for null")
    void deveRetornarNullQuandoProdutoCosifForNull() {
        // Act
        ProdutoCosifDTO dto = mapper.toDTO(null);

        // Assert
        assertNull(dto);
    }

    @Test
    @DisplayName("Deve retornar null quando ProdutoCosifDTO for null")
    void deveRetornarNullQuandoDTOForNull() {
        // Act
        ProdutoCosif produtoCosif = mapper.toDomain(null);

        // Assert
        assertNull(produtoCosif);
    }

    @Test
    @DisplayName("Deve converter ProdutoCosif com status ATIVO")
    void deveConverterProdutoCosifComStatusAtivo() {
        // Arrange
        ProdutoCosif produtoCosif = ProdutoCosif.builder()
                .codigoProduto("PROD03")
                .codigoCosif("COSIF345678")
                .classificacao("CLASS3")
                .status(Status.A)
                .build();

        // Act
        ProdutoCosifDTO dto = mapper.toDTO(produtoCosif);

        // Assert
        assertNotNull(dto);
        assertEquals(Status.A, dto.getStatus());
    }

    @Test
    @DisplayName("Deve converter ProdutoCosif com status INATIVO")
    void deveConverterProdutoCosifComStatusInativo() {
        // Arrange
        ProdutoCosif produtoCosif = ProdutoCosif.builder()
                .codigoProduto("PROD04")
                .codigoCosif("COSIF901234")
                .classificacao("CLASS4")
                .status(Status.I)
                .build();

        // Act
        ProdutoCosifDTO dto = mapper.toDTO(produtoCosif);

        // Assert
        assertNotNull(dto);
        assertEquals(Status.I, dto.getStatus());
    }

    @Test
    @DisplayName("Deve realizar conversão bidirecional mantendo os dados")
    void deveRealizarConversaoBidirecionalMantendoDados() {
        // Arrange
        ProdutoCosif original = ProdutoCosif.builder()
                .codigoProduto("PROD05")
                .codigoCosif("COSIF567890")
                .classificacao("CLASS5")
                .status(Status.A)
                .build();

        // Act
        ProdutoCosifDTO dto = mapper.toDTO(original);
        ProdutoCosif convertido = mapper.toDomain(dto);

        // Assert
        assertNotNull(convertido);
        assertEquals(original.getCodigoProduto(), convertido.getCodigoProduto());
        assertEquals(original.getCodigoCosif(), convertido.getCodigoCosif());
        assertEquals(original.getClassificacao(), convertido.getClassificacao());
        assertEquals(original.getStatus(), convertido.getStatus());
    }

    @Test
    @DisplayName("Deve manter valores nulos nos campos opcionais ao converter para DTO")
    void deveManterValoresNulosAoConverterParaDTO() {
        // Arrange
        ProdutoCosif produtoCosif = ProdutoCosif.builder()
                .codigoProduto("PROD06")
                .codigoCosif("COSIF111111")
                .classificacao(null)
                .status(Status.A)
                .build();

        // Act
        ProdutoCosifDTO dto = mapper.toDTO(produtoCosif);

        // Assert
        assertNotNull(dto);
        assertNull(dto.getClassificacao());
        assertEquals(Status.A, dto.getStatus());
    }

    @Test
    @DisplayName("Deve converter diferentes classificações corretamente")
    void deveConverterDiferentesClassificacoesCorretamente() {
        // Arrange
        String[] classificacoes = {"CLASS_A", "CLASS_B", "CLASS_C", "ESPECIAL"};

        for (String classificacao : classificacoes) {
            ProdutoCosif produtoCosif = ProdutoCosif.builder()
                    .codigoProduto("PROD")
                    .codigoCosif("COSIF")
                    .classificacao(classificacao)
                    .status(Status.A)
                    .build();

            // Act
            ProdutoCosifDTO dto = mapper.toDTO(produtoCosif);

            // Assert
            assertNotNull(dto);
            assertEquals(classificacao, dto.getClassificacao());
        }
    }
}
