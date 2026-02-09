package br.com.produtos.presentation.web.controller;


import br.com.produtos.application.command.MovimentoManualCommand;
import br.com.produtos.application.dto.MovimentoManualDTO;
import br.com.produtos.application.services.MovimentoManualService;
import br.com.produtos.presentation.web.dto.request.MovimentoManualRequest;
import br.com.produtos.presentation.web.dto.response.MovimentoManualResponse;
import br.com.produtos.presentation.web.mapper.MovimentoManualWebMapper;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos/movimento-manual")
@RequiredArgsConstructor
@Tag(name = "MovimentoManual", description = "Operações relacionadas a MovimentoManual")
public class MovimentoManualController {

        private final MovimentoManualService movimentoManualService;
        private final MovimentoManualWebMapper movimentoManualWebMapper;

        @PostMapping
        public ResponseEntity<MovimentoManualResponse> incluirMovimentoManual(@Valid @RequestBody MovimentoManualRequest request) {

                MovimentoManualCommand command = new MovimentoManualCommand(
                        request.mes(),
                        request.ano(),
                        request.numeroLancamento(),
                        request.codigoProduto(),
                        request.codigoCosif(),
                        request.descricao(),
                        request.valor()
                );
                MovimentoManualDTO movimentoManualDTO = movimentoManualService.incluirMovimentoManual(command);
                MovimentoManualResponse response = movimentoManualWebMapper.toResponse(movimentoManualDTO);
                return ResponseEntity.status(HttpStatus.CREATED).body(response);
        }

        @GetMapping
        public ResponseEntity<List<MovimentoManualResponse>> listarMovimentosManuais() {
                List<MovimentoManualDTO> movimentoManualDTOs = movimentoManualService.listarMovimentosManuais();
                List<MovimentoManualResponse> responses = movimentoManualDTOs.stream()
                        .map(movimentoManualWebMapper::toResponse)
                        .toList();
                return ResponseEntity.ok(responses);
        }

        @DeleteMapping("/{ano}/{mes}/{numeroLancamento}/{codigoProduto}/{codigoCosif}")
        public ResponseEntity<Void> excluirMovimentoManual(@PathVariable Integer ano, @PathVariable Integer mes, @PathVariable Long numeroLancamento, @PathVariable String codigoProduto, @PathVariable String codigoCosif) {
                movimentoManualService.excluirMovimentoManual(ano, mes, numeroLancamento, codigoProduto, codigoCosif);
                return ResponseEntity.ok().build();
        }
}
