package com.universidade.matriculas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.universidade.matriculas.exception.NaoEncontradoException;
import com.universidade.matriculas.exception.RegraNegocioException;
import com.universidade.matriculas.model.Curso;
import com.universidade.matriculas.repository.AlunoRepository;
import com.universidade.matriculas.repository.CursoRepository;
import com.universidade.matriculas.repository.DisciplinaRepository;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final AlunoRepository alunoRepository;

    public CursoService(CursoRepository cursoRepository, DisciplinaRepository disciplinaRepository,
            AlunoRepository alunoRepository) {
        this.cursoRepository = cursoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.alunoRepository = alunoRepository;
    }

    public List<Curso> listar() {
        return cursoRepository.findAll();
    }

    public Curso buscar(String id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Curso não encontrado"));
    }

    public Curso salvar(Curso curso) {
        if (curso.getId() != null) {
            buscar(curso.getId());
        }
        return cursoRepository.save(curso);
    }

    public void excluir(String id) {
        buscar(id);
        if (disciplinaRepository.existsByCursoId(id) || alunoRepository.existsByCursoId(id)) {
            throw new RegraNegocioException("Curso possui disciplinas ou alunos vinculados e não pode ser excluído");
        }
        cursoRepository.deleteById(id);
    }
}
