package com.universidade.matriculas.repository;

import java.util.List;

import com.universidade.matriculas.model.StatusMatricula;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.universidade.matriculas.model.Matricula;

public interface MatriculaRepository extends MongoRepository<Matricula, String> {

    List<Matricula> findByAlunoIdAndCurriculoIdAndStatus(String alunoId, String curriculoId, StatusMatricula status);

    List<Matricula> findByCurriculoIdAndDisciplinaIdAndStatus(String curriculoId, String disciplinaId, StatusMatricula status);

    List<Matricula> findByCurriculoIdAndStatus(String curriculoId, StatusMatricula status);

    List<Matricula> findByAlunoIdOrderByDataHoraDesc(String alunoId);

    boolean existsByAlunoId(String alunoId);
}
