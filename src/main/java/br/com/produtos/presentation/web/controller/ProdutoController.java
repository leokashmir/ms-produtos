package br.com.produtos.presentation.web.controller;

import br.com.produtos.presentation.web.dto.ProdutoRequestDto;
import br.com.produtos.presentation.web.dto.ProutoResponseDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {


    private final List<ProdutoRequestDto> produtos = new ArrayList<>();
   // TODO: Retirar o armazenamento temporário em memória e implementar service/repository
    @PostMapping
    public ResponseEntity<ProutoResponseDto> incluirProduto(@Valid @RequestBody ProdutoRequestDto produtoRequestTO) {

        produtos.add(produtoRequestTO);
        ProutoResponseDto response = new ProutoResponseDto();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ProutoResponseDto>> listarProdutos() {
        List<ProutoResponseDto> responses = new ArrayList<>();
        return ResponseEntity.ok(responses);
    }
}
