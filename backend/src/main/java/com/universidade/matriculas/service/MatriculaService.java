package com.universidade.matriculas.service;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import com.universidade.matriculas.exception.NaoEncontradoException;
import com.universidade.matriculas.exception.RegraNegocioException;
import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.model.Curriculo;
import com.universidade.matriculas.model.Disciplina;
import com.universidade.matriculas.model.Matricula;
import com.universidade.matriculas.model.OfertaDisciplina;
import com.universidade.matriculas.model.StatusMatricula;
import com.universidade.matriculas.model.TipoMatricula;
import com.universidade.matriculas.repository.AlunoRepository;
import com.universidade.matriculas.repository.CurriculoRepository;
import com.universidade.matriculas.repository.DisciplinaRepository;
import com.universidade.matriculas.repository.MatriculaRepository;

@Service
public class MatriculaService {

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final MatriculaRepository matriculaRepository;
    private final CurriculoRepository curriculoRepository;
    private final AlunoRepository alunoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final CurriculoService curriculoService;
    private final SistemaCobranca sistemaCobranca;
    private final Clock relogio;

    public MatriculaService(MatriculaRepository matriculaRepository, CurriculoRepository curriculoRepository,
            AlunoRepository alunoRepository, DisciplinaRepository disciplinaRepository,
            CurriculoService curriculoService, SistemaCobranca sistemaCobranca, Clock relogio) {
        this.matriculaRepository = matriculaRepository;
        this.curriculoRepository = curriculoRepository;
        this.alunoRepository = alunoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.curriculoService = curriculoService;
        this.sistemaCobranca = sistemaCobranca;
        this.relogio = relogio;
    }

    public Matricula matricular(String alunoId, String disciplinaId, TipoMatricula tipo) {
        Aluno aluno = buscarAluno(alunoId);
        Curriculo curriculo = curriculoComPeriodoAberto();
        OfertaDisciplina oferta = curriculo.buscarOferta(disciplinaId)
                .orElseThrow(() -> new RegraNegocioException("Disciplina não é oferecida neste semestre"));

        List<Matricula> ativas = matriculaRepository
                .findByAlunoIdAndCurriculoIdAndStatus(alunoId, curriculo.getId(), StatusMatricula.ATIVA);
        if (ativas.stream().anyMatch(matricula -> matricula.getDisciplinaId().equals(disciplinaId))) {
            throw new RegraNegocioException("Você já está matriculado nesta disciplina");
        }
        long quantidadeDoTipo = ativas.stream().filter(matricula -> matricula.getTipo() == tipo).count();
        if (quantidadeDoTipo >= tipo.limite()) {
            throw new RegraNegocioException("Limite de " + tipo.limite() + " disciplinas "
                    + (tipo == TipoMatricula.OBRIGATORIA ? "obrigatórias" : "optativas") + " atingido");
        }

        oferta.registrarInscricao();
        curriculoRepository.save(curriculo);

        Matricula matricula = new Matricula();
        matricula.setAlunoId(alunoId);
        matricula.setCurriculoId(curriculo.getId());
        matricula.setDisciplinaId(disciplinaId);
        matricula.setTipo(tipo);
        matricula.setDataHora(LocalDateTime.now(relogio));
        Matricula salva = matriculaRepository.save(matricula);

        List<Matricula> atualizadas = new ArrayList<>(ativas);
        atualizadas.add(salva);
        sistemaCobranca.notificar(aluno, curriculo, atualizadas);
        return salva;
    }

    public void cancelar(String alunoId, String matriculaId) {
        Aluno aluno = buscarAluno(alunoId);
        Matricula matricula = matriculaRepository.findById(matriculaId)
                .filter(encontrada -> encontrada.getAlunoId().equals(alunoId))
                .orElseThrow(() -> new NaoEncontradoException("Matrícula não encontrada"));
        if (matricula.getStatus() != StatusMatricula.ATIVA) {
            throw new RegraNegocioException("Esta matrícula já está cancelada");
        }
        Curriculo curriculo = curriculoService.buscar(matricula.getCurriculoId());
        validarPeriodo(curriculo);

        matricula.cancelar();
        matriculaRepository.save(matricula);
        curriculo.buscarOferta(matricula.getDisciplinaId()).ifPresent(OfertaDisciplina::registrarCancelamento);
        curriculoRepository.save(curriculo);

        sistemaCobranca.notificar(aluno, curriculo, matriculaRepository
                .findByAlunoIdAndCurriculoIdAndStatus(alunoId, curriculo.getId(), StatusMatricula.ATIVA));
    }

    public List<Matricula> listarDoAluno(String alunoId, String curriculoId) {
        return matriculaRepository.findByAlunoIdAndCurriculoIdAndStatus(alunoId, curriculoId, StatusMatricula.ATIVA);
    }

    public List<Aluno> listarAlunosDaDisciplina(String professorId, String curriculoId, String disciplinaId) {
        Disciplina disciplina = disciplinaRepository.findById(disciplinaId)
                .orElseThrow(() -> new NaoEncontradoException("Disciplina não encontrada"));
        if (!professorId.equals(disciplina.getProfessorId())) {
            throw new AccessDeniedException("Você não leciona esta disciplina");
        }
        List<String> alunoIds = matriculaRepository
                .findByCurriculoIdAndDisciplinaIdAndStatus(curriculoId, disciplinaId, StatusMatricula.ATIVA)
                .stream().map(Matricula::getAlunoId).toList();
        return alunoRepository.findAllById(alunoIds);
    }

    private Curriculo curriculoComPeriodoAberto() {
        Curriculo curriculo = curriculoService.buscarComMatriculasAbertas()
                .orElseThrow(() -> new RegraNegocioException("Não há período de matrículas aberto"));
        validarPeriodo(curriculo);
        return curriculo;
    }

    private void validarPeriodo(Curriculo curriculo) {
        if (!curriculo.periodoAberto(LocalDate.now(relogio))) {
            throw new RegraNegocioException("Fora do período de matrículas ("
                    + curriculo.getPeriodoMatricula().getInicio().format(FORMATO_DATA) + " a "
                    + curriculo.getPeriodoMatricula().getFim().format(FORMATO_DATA) + ")");
        }
    }

    private Aluno buscarAluno(String alunoId) {
        return alunoRepository.findById(alunoId)
                .orElseThrow(() -> new NaoEncontradoException("Aluno não encontrado"));
    }
}
