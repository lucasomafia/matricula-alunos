package com.universidade.matriculas.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Clock;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.universidade.matriculas.exception.RegraNegocioException;
import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.model.Curriculo;
import com.universidade.matriculas.model.Matricula;
import com.universidade.matriculas.model.OfertaDisciplina;
import com.universidade.matriculas.model.PeriodoMatricula;
import com.universidade.matriculas.model.StatusCurriculo;
import com.universidade.matriculas.model.StatusMatricula;
import com.universidade.matriculas.model.TipoMatricula;
import com.universidade.matriculas.repository.AlunoRepository;
import com.universidade.matriculas.repository.CurriculoRepository;
import com.universidade.matriculas.repository.DisciplinaRepository;
import com.universidade.matriculas.repository.MatriculaRepository;

class MatriculaServiceTest {

    private MatriculaRepository matriculaRepository;
    private CurriculoRepository curriculoRepository;
    private AlunoRepository alunoRepository;
    private CurriculoService curriculoService;
    private SistemaCobranca sistemaCobranca;
    private MatriculaService matriculaService;
    private Curriculo curriculo;
    private List<Matricula> ativas;

    @BeforeEach
    void preparar() {
        matriculaRepository = mock(MatriculaRepository.class);
        curriculoRepository = mock(CurriculoRepository.class);
        alunoRepository = mock(AlunoRepository.class);
        curriculoService = mock(CurriculoService.class);
        sistemaCobranca = mock(SistemaCobranca.class);
        Clock relogio = Clock.fixed(LocalDate.of(2027, 1, 15).atStartOfDay(ZoneId.systemDefault()).toInstant(),
                ZoneId.systemDefault());
        matriculaService = new MatriculaService(matriculaRepository, curriculoRepository, alunoRepository,
                mock(DisciplinaRepository.class), curriculoService, sistemaCobranca, relogio);

        Aluno aluno = new Aluno();
        aluno.setId("a1");
        when(alunoRepository.findById("a1")).thenReturn(Optional.of(aluno));

        curriculo = new Curriculo();
        curriculo.setId("c1");
        curriculo.setSemestre("2027/1");
        curriculo.setStatus(StatusCurriculo.MATRICULAS_ABERTAS);
        curriculo.setPeriodoMatricula(new PeriodoMatricula(LocalDate.of(2027, 1, 10), LocalDate.of(2027, 1, 20)));
        List<OfertaDisciplina> ofertas = new ArrayList<>();
        for (int i = 1; i <= 8; i++) {
            ofertas.add(new OfertaDisciplina("d" + i));
        }
        curriculo.setOfertas(ofertas);
        when(curriculoService.buscarComMatriculasAbertas()).thenReturn(Optional.of(curriculo));

        ativas = new ArrayList<>();
        when(matriculaRepository.findByAlunoIdAndCurriculoIdAndStatus("a1", "c1", StatusMatricula.ATIVA))
                .thenReturn(ativas);
        when(matriculaRepository.save(any(Matricula.class))).thenAnswer(chamada -> chamada.getArgument(0));
    }

    private void jaMatriculado(String disciplinaId, TipoMatricula tipo) {
        Matricula matricula = new Matricula();
        matricula.setDisciplinaId(disciplinaId);
        matricula.setTipo(tipo);
        ativas.add(matricula);
    }

    @Test
    void matriculaENotificaSistemaDeCobrancas() {
        Matricula matricula = matriculaService.matricular("a1", "d1", TipoMatricula.OBRIGATORIA);

        assertEquals(StatusMatricula.ATIVA, matricula.getStatus());
        assertEquals(1, curriculo.buscarOferta("d1").orElseThrow().getInscritos());
        verify(sistemaCobranca).notificar(any(), eq(curriculo), anyList());
    }

    @Test
    void recusaQuintaObrigatoria() {
        for (int i = 1; i <= 4; i++) {
            jaMatriculado("d" + i, TipoMatricula.OBRIGATORIA);
        }
        RegraNegocioException erro = assertThrows(RegraNegocioException.class,
                () -> matriculaService.matricular("a1", "d5", TipoMatricula.OBRIGATORIA));
        assertTrue(erro.getMessage().contains("4"));
        verify(sistemaCobranca, never()).notificar(any(), any(), anyList());
    }

    @Test
    void recusaTerceiraOptativa() {
        jaMatriculado("d5", TipoMatricula.OPTATIVA);
        jaMatriculado("d6", TipoMatricula.OPTATIVA);
        assertThrows(RegraNegocioException.class,
                () -> matriculaService.matricular("a1", "d7", TipoMatricula.OPTATIVA));
    }

    @Test
    void permiteQuatroObrigatoriasEDuasOptativas() {
        for (int i = 1; i <= 4; i++) {
            jaMatriculado("d" + i, TipoMatricula.OBRIGATORIA);
        }
        jaMatriculado("d5", TipoMatricula.OPTATIVA);
        Matricula matricula = matriculaService.matricular("a1", "d6", TipoMatricula.OPTATIVA);
        assertEquals("d6", matricula.getDisciplinaId());
    }

    @Test
    void recusaMatriculaRepetida() {
        jaMatriculado("d1", TipoMatricula.OBRIGATORIA);
        assertThrows(RegraNegocioException.class,
                () -> matriculaService.matricular("a1", "d1", TipoMatricula.OPTATIVA));
    }

    @Test
    void recusaDisciplinaLotada() {
        OfertaDisciplina oferta = curriculo.buscarOferta("d1").orElseThrow();
        for (int i = 0; i < 60; i++) {
            oferta.registrarInscricao();
        }
        assertThrows(RegraNegocioException.class,
                () -> matriculaService.matricular("a1", "d1", TipoMatricula.OBRIGATORIA));
    }

    @Test
    void recusaForaDoPeriodo() {
        curriculo.setPeriodoMatricula(new PeriodoMatricula(LocalDate.of(2027, 2, 1), LocalDate.of(2027, 2, 10)));
        assertThrows(RegraNegocioException.class,
                () -> matriculaService.matricular("a1", "d1", TipoMatricula.OBRIGATORIA));
    }

    @Test
    void recusaSemPeriodoAberto() {
        when(curriculoService.buscarComMatriculasAbertas()).thenReturn(Optional.empty());
        assertThrows(RegraNegocioException.class,
                () -> matriculaService.matricular("a1", "d1", TipoMatricula.OBRIGATORIA));
    }
}
