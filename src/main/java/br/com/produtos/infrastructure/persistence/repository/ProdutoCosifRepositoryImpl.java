package br.com.produtos.infrastructure.persistence.repository;

import br.com.produtos.domain.produto.ProdutoCosif;
import br.com.produtos.domain.produto.repository.ProdutoCosifInterface;
import br.com.produtos.infrastructure.persistence.adapter.ProdutoCosifJpaRepository;
import br.com.produtos.infrastructure.persistence.jpa.ProdutoCosifEntity;
import br.com.produtos.infrastructure.persistence.jpa.ProdutoCosifId;
import br.com.produtos.infrastructure.persistence.mapper.ProdutoCosifMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ProdutoCosifRepositoryImpl implements ProdutoCosifInterface {

        private final ProdutoCosifJpaRepository produtoCosifRepository;
        private final ProdutoCosifMapper produtoCosifMapper;


        @Override
        public List<ProdutoCosif> buscar() {
                return produtoCosifRepository.findAll().stream()
                        .map(produtoCosifMapper::toDomain)
                        .toList();
        }

        @Override
        public ProdutoCosif salvar(ProdutoCosif produtoCosif) {
                ProdutoCosifEntity entity = produtoCosifMapper.toEntity(produtoCosif);
                ProdutoCosifEntity produtoCosifSalvo = produtoCosifRepository.save(entity);
                return produtoCosifMapper.toDomain(produtoCosifSalvo);
        }

        @Override
        public void deletar(String produtoCodigo, String cosifCodigo) {
                produtoCosifRepository.deleteById(new ProdutoCosifId(produtoCodigo, cosifCodigo));
        }

        @Override
        public ProdutoCosif buscar(String produtoCodigo, String cosifCodigo) {
                ProdutoCosifEntity entity = produtoCosifRepository.findById(new ProdutoCosifId(produtoCodigo, cosifCodigo)).orElse(null);
                return entity != null ? produtoCosifMapper.toDomain(entity) : null;
        }

        @Override
        public boolean buscarPorCodigoProdutoECodigoCosif(String codProduto, String codigoCosif) {
                return produtoCosifRepository.findById(new ProdutoCosifId(codProduto, codigoCosif)).isPresent();
        }

        @Override
        public List<ProdutoCosif> buscarPorCodigoProduto(String codigoProduto) {
                List<ProdutoCosifEntity> entities = produtoCosifRepository.findByCodigoProduto(codigoProduto);
                return entities.stream()
                        .map(produtoCosifMapper::toDomain)
                        .toList();
        }
}