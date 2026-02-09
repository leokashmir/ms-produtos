package br.com.produtos.application.services;

import br.com.produtos.application.command.ProdutoCommand;
import br.com.produtos.application.dto.ProdutoDTO;
import br.com.produtos.application.mapper.ProdutoAplicationMapper;
import br.com.produtos.domain.produto.Produto;
import br.com.produtos.domain.produto.Status;
import br.com.produtos.domain.produto.repository.ProdutoInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ProdutoService {

        private final ProdutoInterface produtoInterface;
        private final ProdutoAplicationMapper produtoAplicationMapper;

        public ProdutoDTO criarProduto(ProdutoCommand command) {

                String codigo = gerarCodigoProduto();

                Produto produto = Produto.builder()
                        .codigo(codigo)
                        .descricao(command.descricao())
                        .status(Status.valueOf(command.status()))
                        .build();

                produto = produtoInterface.salvar(produto);

                return produtoAplicationMapper.toDTO(produto);
        }

        private String gerarCodigoProduto() {
                String codigo = "PR";
                long timestamp = System.currentTimeMillis();
                do {
                        codigo += String.format("%02d", (timestamp % 100));
                } while (produtoInterface.buscarPorCodigo(codigo).isPresent());
                return codigo;
        }


        public ProdutoDTO atualizarProduto(String codigo, ProdutoCommand command) {
                Produto produto = produtoInterface.buscarPorCodigo(codigo).orElseThrow();
                produto.setDescricao(command.descricao());
                produto.setStatus(Status.valueOf(command.status()));

                produto = produtoInterface.atualizarProduto(produto);

                return produtoAplicationMapper.toDTO(produto);
        }

        public ProdutoDTO buscarProdutoCodigo(String codigo) {
                Produto produto = produtoInterface.buscarPorCodigo(codigo).orElseThrow();
                return produtoAplicationMapper.toDTO(produto);
        }

        public List<ProdutoDTO> buscarProdutoPorListaDeCodigos(Set<String> codigos) {
                List<Produto> produtos = produtoInterface.buscarProdutoPorListaDeCodigos(codigos).orElseThrow();
                return produtos.stream()
                        .map(produtoAplicationMapper::toDTO)
                        .toList();
        }

        public List<ProdutoDTO> listarProdutos() {
                List<Produto> produtos = produtoInterface.listar();
                return produtos.stream()
                        .map(produtoAplicationMapper::toDTO)
                        .toList();
        }
}
