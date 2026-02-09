package br.com.produtos.presentation.web.controller;

import br.com.produtos.application.command.ProdutoCommand;
import br.com.produtos.application.dto.ProdutoDTO;
import br.com.produtos.application.services.ProdutoService;
import br.com.produtos.presentation.web.dto.request.ProdutoRequest;
import br.com.produtos.presentation.web.dto.response.ProdutoResponse;
import br.com.produtos.presentation.web.mapper.ProdutoWebMapper;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/produtos")
@RequiredArgsConstructor
@Tag(name = "Produtos", description = "Operações relacionadas a Produtos")
public class ProdutoController {

        private final ProdutoService produtoService;
        private final ProdutoWebMapper produtoWebMapper;


        @PostMapping
        public ResponseEntity<ProdutoResponse> criar(@Valid @RequestBody ProdutoRequest request) {

                ProdutoCommand command = new ProdutoCommand(
                        request.descricaoProduto(),
                        request.status()
                );
                ProdutoDTO produtoDTO = produtoService.criarProduto(command);
                ProdutoResponse response = produtoWebMapper.toResponse(produtoDTO);

                return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }

        @GetMapping
        public ResponseEntity<List<ProdutoResponse>> listar() {
                List<ProdutoDTO> produtoDTOs = produtoService.listarProdutos();
                List<ProdutoResponse> responses = produtoDTOs.stream()
                        .map(produtoWebMapper::toResponse)
                        .toList();

                return ResponseEntity.status(HttpStatus.OK).body(responses);

        }

        @GetMapping("/{codigo}")
        public ResponseEntity<ProdutoResponse> buscar(@PathVariable String codigo) {

                ProdutoDTO produtoDTO = produtoService.buscarProdutoCodigo(codigo);
                ProdutoResponse response = produtoWebMapper.toResponse(produtoDTO);

                return ResponseEntity.status(HttpStatus.OK).body(response);
        }

        @PutMapping("/{codigo}")
        public ResponseEntity<ProdutoResponse> atualizar(
                @PathVariable String codigo,
                @Valid @RequestBody ProdutoRequest request) {

                ProdutoCommand command = new ProdutoCommand(
                        request.descricaoProduto(),
                        request.status()
                );
                ProdutoDTO produtoDTO = produtoService.atualizarProduto(codigo, command);
                ProdutoResponse response = produtoWebMapper.toResponse(produtoDTO);

                return ResponseEntity.status(HttpStatus.OK).body(response);
        }


}
