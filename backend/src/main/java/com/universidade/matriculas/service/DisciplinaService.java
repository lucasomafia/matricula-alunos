package com.universidade.matriculas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.universidade.matriculas.exception.NaoEncontradoException;
import com.universidade.matriculas.exception.RegraNegocioException;
import com.universidade.matriculas.model.Disciplina;
import com.universidade.matriculas.repository.CurriculoRepository;
import com.universidade.matriculas.repository.CursoRepository;
import com.universidade.matriculas.repository.DisciplinaRepository;
import com.universidade.matriculas.repository.ProfessorRepository;

@Service
public class DisciplinaService {

    private final DisciplinaRepository disciplinaRepository;
    private final CursoRepository cursoRepository;
    private final ProfessorRepository professorRepository;
    private final CurriculoRepository curriculoRepository;

    public DisciplinaService(DisciplinaRepository disciplinaRepository, CursoRepository cursoRepository,
            ProfessorRepository professorRepository, CurriculoRepository curriculoRepository) {
        this.disciplinaRepository = disciplinaRepository;
        this.cursoRepository = cursoRepository;
        this.professorRepository = professorRepository;
        this.curriculoRepository = curriculoRepository;
    }

    public List<Disciplina> listar() {
        return disciplinaRepository.findAll();
    }

    public Disciplina buscar(String id) {
        return disciplinaRepository.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Disciplina não encontrada"));
    }

    public List<Disciplina> listarPorProfessor(String professorId) {
        return disciplinaRepository.findByProfessorId(professorId);
    }

    public Disciplina salvar(Disciplina disciplina) {
        if (disciplina.getId() != null) {
            buscar(disciplina.getId());
        }
        if (!cursoRepository.existsById(disciplina.getCursoId())) {
            throw new RegraNegocioException("Curso informado não existe");
        }
        if (disciplina.getProfessorId() != null && !disciplina.getProfessorId().isBlank()
                && !professorRepository.existsById(disciplina.getProfessorId())) {
            throw new RegraNegocioException("Professor informado não existe");
        }
        if (disciplina.getProfessorId() != null && disciplina.getProfessorId().isBlank()) {
            disciplina.setProfessorId(null);
        }
        return disciplinaRepository.save(disciplina);
    }

    public void excluir(String id) {
        buscar(id);
        if (curriculoRepository.existsByOfertasDisciplinaId(id)) {
            throw new RegraNegocioException("Disciplina já foi oferecida em um currículo e não pode ser excluída");
        }
        disciplinaRepository.deleteById(id);
    }
}
