package com.universidade.matriculas.repository;

import java.util.List;
import java.util.Optional;

import com.universidade.matriculas.model.StatusCurriculo;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.universidade.matriculas.model.Curriculo;

public interface CurriculoRepository extends MongoRepository<Curriculo, String> {

    Optional<Curriculo> findFirstByStatus(StatusCurriculo status);

    List<Curriculo> findAllByOrderBySemestreDesc();

    boolean existsByOfertasDisciplinaId(String disciplinaId);

    boolean existsBySemestre(String semestre);
}
