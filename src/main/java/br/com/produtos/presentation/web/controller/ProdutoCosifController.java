package br.com.produtos.presentation.web.controller;

import br.com.produtos.application.dto.ProdutoCosifDTO;
import br.com.produtos.application.services.ProdutoCosifService;
import br.com.produtos.domain.produto.Status;
import br.com.produtos.presentation.web.dto.request.CosifRequest;
import br.com.produtos.presentation.web.dto.response.ProdutoCosifResponse;
import br.com.produtos.presentation.web.mapper.ProdutoCosifWebMapper;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos/cosif")
@RequiredArgsConstructor
@Tag(name = "Produtos COSIF", description = "Operações relacionadas aos códigos COSIF dos produtos")
public class ProdutoCosifController {

        private final ProdutoCosifService produtoCosifService;
        private final ProdutoCosifWebMapper produtoCosifWebMapper;

        @PostMapping
        public ResponseEntity<ProdutoCosifResponse> criar(
                @Valid @RequestBody CosifRequest request) {

                ProdutoCosifDTO dto = ProdutoCosifDTO.builder()
                        .codigoCosif(request.codigoCosif())
                        .classificacao(request.codigoClassificacao())
                        .status(Status.A)
                        .build();

                ProdutoCosifDTO produtoCosifDTO = produtoCosifService.criarProdutoCosif(dto);
                ProdutoCosifResponse response = produtoCosifWebMapper.toResponse(produtoCosifDTO);

                return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }

        @GetMapping
        public ResponseEntity<List<ProdutoCosifResponse>> buscar() {

                List<ProdutoCosifDTO> produtoCosifDTOs = produtoCosifService.listarProdutosCosif();
                List<ProdutoCosifResponse> response = produtoCosifDTOs.stream()
                        .map(produtoCosifWebMapper::toResponse)
                        .toList();

                return ResponseEntity.status(HttpStatus.OK).body(response);
        }

        @GetMapping("/{codigoProduto}")
        public ResponseEntity<List<ProdutoCosifResponse>> buscarPorIdProduto(@PathVariable String codigoProduto) {

                List<ProdutoCosifDTO> produtoCosifDTOs = produtoCosifService.listarProdutosCosifPorCodigoProduto(codigoProduto);
                List<ProdutoCosifResponse> response = produtoCosifDTOs.stream()
                        .map(produtoCosifWebMapper::toResponse)
                        .toList();

                return ResponseEntity.status(HttpStatus.OK).body(response);
        }

        @PutMapping("/{codigoProduto}/{codigoCosif}")
        public ResponseEntity<ProdutoCosifResponse> atualizar(
                @PathVariable String codigoProduto,
                @PathVariable String codigoCosif,
                @Valid @RequestBody CosifRequest request) {

                ProdutoCosifDTO dto = ProdutoCosifDTO.builder()
                        .codigoProduto(codigoProduto)
                        .codigoCosif(request.codigoCosif())
                        .classificacao(request.codigoClassificacao())
                        .build();

                ProdutoCosifDTO produtoCosifDTO = produtoCosifService.atualizarProdutoCosif(codigoProduto, codigoCosif, dto);
                ProdutoCosifResponse response = produtoCosifWebMapper.toResponse(produtoCosifDTO);

                return ResponseEntity.status(HttpStatus.OK).body(response);
        }

        @DeleteMapping("/{codigoProduto}/{codigoCosif}")
        public ResponseEntity<Void> deletar(
                @PathVariable String codigoProduto,
                @PathVariable String codigoCosif) {

                produtoCosifService.deletarProdutoCosif(codigoProduto, codigoCosif);

                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
}
