package br.com.produtos.infrastructure.persistence.repository;

import br.com.produtos.domain.movimentomanual.MovimentoManual;
import br.com.produtos.domain.movimentomanual.repository.MovimentoManualInterface;
import br.com.produtos.infrastructure.persistence.adapter.MovimentoManualJpaRepository;
import br.com.produtos.infrastructure.persistence.jpa.MovimentoManualEntity;
import br.com.produtos.infrastructure.persistence.mapper.MovimentoManualMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository @RequiredArgsConstructor
public class MovimentoManualRepositoryImpl implements MovimentoManualInterface {

        private final MovimentoManualJpaRepository jpaRepository;
        private final MovimentoManualMapper movimentoManualMapper;



        @Override
        public List<MovimentoManual> buscar() {
                return jpaRepository.findAll()
                        .stream().map(movimentoManualMapper::toDomain).toList();
        }

        @Override
        public MovimentoManual salvar(MovimentoManual movimento) {
                MovimentoManualEntity entity = movimentoManualMapper.toEntity(movimento);
                MovimentoManualEntity movimentoManual = jpaRepository.save(entity);
                return movimentoManualMapper.toDomain(movimentoManual);
        }
}
