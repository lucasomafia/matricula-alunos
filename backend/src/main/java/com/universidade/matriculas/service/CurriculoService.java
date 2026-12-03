package com.universidade.matriculas.service;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.universidade.matriculas.exception.NaoEncontradoException;
import com.universidade.matriculas.exception.RegraNegocioException;
import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.model.Curriculo;
import com.universidade.matriculas.model.Matricula;
import com.universidade.matriculas.model.OfertaDisciplina;
import com.universidade.matriculas.model.PeriodoMatricula;
import com.universidade.matriculas.model.StatusCurriculo;
import com.universidade.matriculas.model.StatusMatricula;
import com.universidade.matriculas.model.StatusOferta;
import com.universidade.matriculas.repository.AlunoRepository;
import com.universidade.matriculas.repository.CurriculoRepository;
import com.universidade.matriculas.repository.DisciplinaRepository;
import com.universidade.matriculas.repository.MatriculaRepository;

@Service
public class CurriculoService {

    private final CurriculoRepository curriculoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final MatriculaRepository matriculaRepository;
    private final AlunoRepository alunoRepository;
    private final SistemaCobranca sistemaCobranca;

    public CurriculoService(CurriculoRepository curriculoRepository, DisciplinaRepository disciplinaRepository,
            MatriculaRepository matriculaRepository, AlunoRepository alunoRepository, SistemaCobranca sistemaCobranca) {
        this.curriculoRepository = curriculoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.matriculaRepository = matriculaRepository;
        this.alunoRepository = alunoRepository;
        this.sistemaCobranca = sistemaCobranca;
    }

    public List<Curriculo> listar() {
        return curriculoRepository.findAllByOrderBySemestreDesc();
    }

    public Curriculo buscar(String id) {
        return curriculoRepository.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Currículo não encontrado"));
    }

    public Optional<Curriculo> buscarComMatriculasAbertas() {
        return curriculoRepository.findFirstByStatus(StatusCurriculo.MATRICULAS_ABERTAS);
    }

    public Curriculo gerar(String semestre, List<String> disciplinaIds, LocalDate inicio, LocalDate fim) {
        if (curriculoRepository.existsBySemestre(semestre)) {
            throw new RegraNegocioException("Já existe currículo para o semestre " + semestre);
        }
        Curriculo curriculo = new Curriculo();
        preencher(curriculo, semestre, disciplinaIds, inicio, fim);
        return curriculoRepository.save(curriculo);
    }

    public Curriculo atualizar(String id, String semestre, List<String> disciplinaIds, LocalDate inicio, LocalDate fim) {
        Curriculo curriculo = buscar(id);
        if (curriculo.getStatus() != StatusCurriculo.EM_PREPARACAO) {
            throw new RegraNegocioException("Só é possível alterar currículo em preparação");
        }
        if (!curriculo.getSemestre().equals(semestre) && curriculoRepository.existsBySemestre(semestre)) {
            throw new RegraNegocioException("Já existe currículo para o semestre " + semestre);
        }
        preencher(curriculo, semestre, disciplinaIds, inicio, fim);
        return curriculoRepository.save(curriculo);
    }

    public Curriculo abrirPeriodo(String id) {
        Curriculo curriculo = buscar(id);
        if (curriculo.getStatus() != StatusCurriculo.EM_PREPARACAO) {
            throw new RegraNegocioException("O período de matrículas deste currículo já foi aberto");
        }
        if (buscarComMatriculasAbertas().isPresent()) {
            throw new RegraNegocioException("Já existe outro currículo com período de matrículas aberto");
        }
        curriculo.setStatus(StatusCurriculo.MATRICULAS_ABERTAS);
        return curriculoRepository.save(curriculo);
    }

    public Curriculo encerrarPeriodo(String id) {
        Curriculo curriculo = buscar(id);
        if (curriculo.getStatus() != StatusCurriculo.MATRICULAS_ABERTAS) {
            throw new RegraNegocioException("O período de matrículas deste currículo não está aberto");
        }
        List<Matricula> matriculas = matriculaRepository.findByCurriculoIdAndStatus(id, StatusMatricula.ATIVA);
        Set<String> alunosAfetados = new LinkedHashSet<>();
        for (OfertaDisciplina oferta : curriculo.getOfertas()) {
            oferta.encerrarPeriodo();
            if (oferta.getStatus() == StatusOferta.CANCELADA) {
                for (Matricula matricula : matriculas) {
                    if (matricula.getDisciplinaId().equals(oferta.getDisciplinaId())) {
                        matricula.cancelar();
                        matriculaRepository.save(matricula);
                        alunosAfetados.add(matricula.getAlunoId());
                    }
                }
            }
        }
        curriculo.setStatus(StatusCurriculo.MATRICULAS_ENCERRADAS);
        Curriculo salvo = curriculoRepository.save(curriculo);
        for (String alunoId : alunosAfetados) {
            Aluno aluno = alunoRepository.findById(alunoId).orElseThrow();
            sistemaCobranca.notificar(aluno, salvo,
                    matriculaRepository.findByAlunoIdAndCurriculoIdAndStatus(alunoId, id, StatusMatricula.ATIVA));
        }
        return salvo;
    }

    private void preencher(Curriculo curriculo, String semestre, List<String> disciplinaIds, LocalDate inicio, LocalDate fim) {
        if (disciplinaIds == null || disciplinaIds.isEmpty()) {
            throw new RegraNegocioException("Informe ao menos uma disciplina");
        }
        if (fim.isBefore(inicio)) {
            throw new RegraNegocioException("A data de fim do período deve ser posterior ao início");
        }
        Set<String> semRepeticao = new LinkedHashSet<>(disciplinaIds);
        for (String disciplinaId : semRepeticao) {
            if (!disciplinaRepository.existsById(disciplinaId)) {
                throw new RegraNegocioException("Disciplina não encontrada: " + disciplinaId);
            }
        }
        curriculo.setSemestre(semestre);
        curriculo.setPeriodoMatricula(new PeriodoMatricula(inicio, fim));
        curriculo.setOfertas(semRepeticao.stream().map(OfertaDisciplina::new).toList());
    }
}
