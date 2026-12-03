package com.universidade.matriculas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.model.Matricula;
import com.universidade.matriculas.model.TipoMatricula;

@Service
public class MatriculaService {

    public Matricula matricular(String alunoId, String disciplinaId, TipoMatricula tipo) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public void cancelar(String alunoId, String matriculaId) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public List<Matricula> listarDoAluno(String alunoId, String curriculoId) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public List<Aluno> listarAlunosDaDisciplina(String professorId, String curriculoId, String disciplinaId) {
        throw new UnsupportedOperationException("Não implementado");
    }
}
