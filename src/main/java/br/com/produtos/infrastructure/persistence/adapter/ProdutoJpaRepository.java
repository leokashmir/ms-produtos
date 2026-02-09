package br.com.produtos.infrastructure.persistence.adapter;

import br.com.produtos.infrastructure.persistence.jpa.ProdutoEntity;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface ProdutoJpaRepository extends JpaRepository<ProdutoEntity, String> {
        List<ProdutoEntity> findByCodigoIn(Collection<String> codigos, Sort sort);
}
