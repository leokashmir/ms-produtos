package br.com.produtos.infrastructure.persistence.adapter;

import br.com.produtos.infrastructure.persistence.jpa.MovimentoManualEntity;
import br.com.produtos.infrastructure.persistence.jpa.MovimentoManualId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimentoManualJpaRepository extends JpaRepository<MovimentoManualEntity, MovimentoManualId> {
}
