package br.com.produtos.infrastructure.persistence.adapter;

import br.com.produtos.infrastructure.persistence.jpa.ProdutoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoJpaRepository extends JpaRepository<ProdutoEntity, String> {
}
