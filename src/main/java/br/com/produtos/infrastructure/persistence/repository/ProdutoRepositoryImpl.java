package br.com.produtos.infrastructure.persistence.repository;

import br.com.produtos.application.dto.ProdutoDTO;
import br.com.produtos.domain.produto.Produto;
import br.com.produtos.domain.produto.repository.ProdutoInterface;
import br.com.produtos.infrastructure.persistence.adapter.ProdutoJpaRepository;
import br.com.produtos.infrastructure.persistence.jpa.ProdutoEntity;
import br.com.produtos.infrastructure.persistence.mapper.ProdutoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;


@Repository
@RequiredArgsConstructor
public class ProdutoRepositoryImpl implements ProdutoInterface  {

        private final ProdutoJpaRepository produtoRepository;
        private final ProdutoMapper produtoMapper;

        @Override
        public Produto salvar(Produto produto) {
                ProdutoEntity entity = produtoMapper.toEntity(produto);
                ProdutoEntity produtoSalvo = produtoRepository.save(entity);
                return produtoMapper.toDomain(produtoSalvo);

        }

        @Override
        public List<Produto> listar() {
                return produtoRepository.findAll().stream()
                        .map(produtoMapper::toDomain)
                        .toList();
        }

        @Override
        public Optional<Produto> buscarPorCodigo(String codigo) {
                return produtoRepository.findById(codigo).map(produtoMapper::toDomain);
        }

        @Override
        public Produto atualizarProduto(Produto produto) {
                ProdutoEntity entity = produtoMapper.toEntity(produto);
                ProdutoEntity produtoSalvo = produtoRepository.save(entity);
                return produtoMapper.toDomain(produtoSalvo);
        }

        @Override
        public void deletar(String codigo) {
                produtoRepository.deleteById(codigo);
        }

        @Override
        public Optional<List<Produto>> buscarProdutoPorListaDeCodigos(Set<String> codigos) {
                List<ProdutoEntity> entities = produtoRepository.findByCodigoIn(codigos, Sort.by(Sort.Direction.ASC, "codigo"));
                return Optional.of(entities.stream()
                        .map(produtoMapper::toDomain)
                        .toList());
        }
}
