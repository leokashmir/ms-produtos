package br.com.produtos.application.mapper;

import br.com.produtos.application.dto.MovimentoManualDTO;
import br.com.produtos.domain.movimentomanual.MovimentoManual;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes do MovimentoManualAplicationMapper")
class MovimentoManualAplicationMapperTest {

    private MovimentoManualAplicationMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = Mappers.getMapper(MovimentoManualAplicationMapper.class);
    }

    @Test
    @DisplayName("Deve converter MovimentoManual para MovimentoManualDTO")
    void deveConverterMovimentoManualParaDTO() {
        // Arrange
        MovimentoManual movimentoManual = MovimentoManual.builder()
                .mes(12)
                .ano(2024)
                .numeroLancamento(1001L)
                .codigoProduto("PROD01")
                .codigoCosif("COSIF123456")
                .descricao("Movimento manual de teste")
                .dataMovimento(LocalDateTime.of(2024, 12, 15, 10, 30))
                .usuario("SYSTEM")
                .valor(new BigDecimal("1500.50"))
                .build();

        // Act
        MovimentoManualDTO dto = mapper.toDTO(movimentoManual);

        // Assert
        assertNotNull(dto);
        assertEquals(movimentoManual.getMes(), dto.getMes());
        assertEquals(movimentoManual.getAno(), dto.getAno());
        assertEquals(movimentoManual.getNumeroLancamento(), dto.getNumeroLancamento());
        assertEquals(movimentoManual.getCodigoProduto(), dto.getCodigoProduto());
        assertEquals(movimentoManual.getDescricao(), dto.getDescricao());
        assertEquals(movimentoManual.getValor(), dto.getValor());
    }

    @Test
    @DisplayName("Deve converter MovimentoManualDTO para MovimentoManual")
    void deveConverterDTOParaMovimentoManual() {
        // Arrange
        MovimentoManualDTO dto = MovimentoManualDTO.builder()
                .mes(11)
                .ano(2024)
                .numeroLancamento(2002L)
                .codigoProduto("PROD02")
                .descricaoProduto("Produto 02")
                .descricao("Movimento manual DTO")
                .valor(new BigDecimal("2500.75"))
                .build();

        // Act
        MovimentoManual movimentoManual = mapper.toDomain(dto);

        // Assert
        assertNotNull(movimentoManual);
        assertEquals(dto.getMes(), movimentoManual.getMes());
        assertEquals(dto.getAno(), movimentoManual.getAno());
        assertEquals(dto.getNumeroLancamento(), movimentoManual.getNumeroLancamento());
        assertEquals(dto.getCodigoProduto(), movimentoManual.getCodigoProduto());
        assertEquals(dto.getDescricao(), movimentoManual.getDescricao());
        assertEquals(dto.getValor(), movimentoManual.getValor());
    }

    @Test
    @DisplayName("Deve retornar null quando MovimentoManual for null")
    void deveRetornarNullQuandoMovimentoManualForNull() {
        // Act
        MovimentoManualDTO dto = mapper.toDTO(null);

        // Assert
        assertNull(dto);
    }

    @Test
    @DisplayName("Deve retornar null quando MovimentoManualDTO for null")
    void deveRetornarNullQuandoDTOForNull() {
        // Act
        MovimentoManual movimentoManual = mapper.toDomain(null);

        // Assert
        assertNull(movimentoManual);
    }

    @Test
    @DisplayName("Deve manter valores nulos nos campos opcionais ao converter para DTO")
    void deveManterValoresNulosAoConverterParaDTO() {
        // Arrange
        MovimentoManual movimentoManual = MovimentoManual.builder()
                .mes(12)
                .ano(2024)
                .numeroLancamento(1001L)
                .codigoProduto("PROD01")
                .codigoCosif("COSIF123456")
                .descricao(null)
                .dataMovimento(null)
                .usuario(null)
                .valor(new BigDecimal("1500.50"))
                .build();

        // Act
        MovimentoManualDTO dto = mapper.toDTO(movimentoManual);

        // Assert
        assertNotNull(dto);
        assertNull(dto.getDescricao());
    }

    @Test
    @DisplayName("Deve realizar conversão bidirecional mantendo os dados")
    void deveRealizarConversaoBidirecionalMantendoDados() {
        // Arrange
        MovimentoManual original = MovimentoManual.builder()
                .mes(10)
                .ano(2024)
                .numeroLancamento(3003L)
                .codigoProduto("PROD03")
                .codigoCosif("COSIF345678")
                .descricao("Teste bidirecional")
                .dataMovimento(LocalDateTime.of(2024, 10, 10, 10, 30))
                .usuario("ADMIN")
                .valor(new BigDecimal("3000.00"))
                .build();

        // Act
        MovimentoManualDTO dto = mapper.toDTO(original);
        MovimentoManual convertido = mapper.toDomain(dto);

        // Assert
        assertNotNull(convertido);
        assertEquals(original.getMes(), convertido.getMes());
        assertEquals(original.getAno(), convertido.getAno());
        assertEquals(original.getNumeroLancamento(), convertido.getNumeroLancamento());
        assertEquals(original.getCodigoProduto(), convertido.getCodigoProduto());
        assertEquals(original.getDescricao(), convertido.getDescricao());
        assertEquals(original.getValor(), convertido.getValor());
    }
}
