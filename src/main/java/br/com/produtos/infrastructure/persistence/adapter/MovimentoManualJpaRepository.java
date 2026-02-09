package br.com.produtos.infrastructure.persistence.adapter;

import br.com.produtos.infrastructure.persistence.jpa.MovimentoManualEntity;
import br.com.produtos.infrastructure.persistence.jpa.MovimentoManualId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MovimentoManualJpaRepository extends JpaRepository<MovimentoManualEntity, MovimentoManualId> {

        Optional<MovimentoManualEntity> findTopByAnoAndMesOrderByNumeroLancamentoDesc(Integer ano, Integer mes);

}
