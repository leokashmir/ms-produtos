package br.com.produtos.infrastructure.persistence.adapter;

import br.com.produtos.infrastructure.persistence.jpa.ProdutoCosifEntity;
import br.com.produtos.infrastructure.persistence.jpa.ProdutoCosifId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoCosifJpaRepository extends JpaRepository<ProdutoCosifEntity, ProdutoCosifId> {
}
