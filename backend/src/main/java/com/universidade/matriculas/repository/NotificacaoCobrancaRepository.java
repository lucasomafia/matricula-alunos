package com.universidade.matriculas.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.universidade.matriculas.model.NotificacaoCobranca;

public interface NotificacaoCobrancaRepository extends MongoRepository<NotificacaoCobranca, String> {

    List<NotificacaoCobranca> findAllByOrderByDataHoraDesc();

    Optional<NotificacaoCobranca> findFirstByAlunoIdAndCurriculoIdOrderByDataHoraDesc(String alunoId, String curriculoId);
}
