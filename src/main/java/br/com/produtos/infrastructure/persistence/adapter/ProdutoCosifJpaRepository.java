package br.com.produtos.infrastructure.persistence.adapter;

import br.com.produtos.domain.produto.ProdutoCosif;
import br.com.produtos.infrastructure.persistence.jpa.ProdutoCosifEntity;
import br.com.produtos.infrastructure.persistence.jpa.ProdutoCosifId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdutoCosifJpaRepository extends JpaRepository<ProdutoCosifEntity, ProdutoCosifId> {
        List<ProdutoCosifEntity> findByCodigoProduto(String codigoProduto);
}
