package com.universidade.matriculas.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.universidade.matriculas.exception.RegraNegocioException;

class OfertaDisciplinaTest {

    @Test
    void encerraInscricoesAoAtingirSessentaAlunos() {
        OfertaDisciplina oferta = new OfertaDisciplina("d1");
        for (int i = 0; i < 60; i++) {
            oferta.registrarInscricao();
        }
        assertEquals(StatusOferta.INSCRICOES_ENCERRADAS, oferta.getStatus());
        assertFalse(oferta.temVaga());
        assertThrows(RegraNegocioException.class, oferta::registrarInscricao);
    }

    @Test
    void reabreInscricoesQuandoAlguemCancela() {
        OfertaDisciplina oferta = new OfertaDisciplina("d1");
        for (int i = 0; i < 60; i++) {
            oferta.registrarInscricao();
        }
        oferta.registrarCancelamento();
        assertEquals(StatusOferta.ABERTA, oferta.getStatus());
        assertEquals(59, oferta.getInscritos());
        assertTrue(oferta.temVaga());
    }

    @Test
    void ficaAtivaComTresAlunosAoEncerrarPeriodo() {
        OfertaDisciplina oferta = new OfertaDisciplina("d1");
        oferta.registrarInscricao();
        oferta.registrarInscricao();
        oferta.registrarInscricao();
        oferta.encerrarPeriodo();
        assertEquals(StatusOferta.ATIVA, oferta.getStatus());
    }

    @Test
    void eCanceladaComMenosDeTresAlunosAoEncerrarPeriodo() {
        OfertaDisciplina oferta = new OfertaDisciplina("d1");
        oferta.registrarInscricao();
        oferta.registrarInscricao();
        oferta.encerrarPeriodo();
        assertEquals(StatusOferta.CANCELADA, oferta.getStatus());
    }

    @Test
    void periodoAbertoSomenteEntreInicioEFim() {
        Curriculo curriculo = new Curriculo();
        curriculo.setPeriodoMatricula(new PeriodoMatricula(LocalDate.of(2027, 1, 10), LocalDate.of(2027, 1, 20)));
        curriculo.setStatus(StatusCurriculo.MATRICULAS_ABERTAS);
        assertTrue(curriculo.periodoAberto(LocalDate.of(2027, 1, 10)));
        assertTrue(curriculo.periodoAberto(LocalDate.of(2027, 1, 20)));
        assertFalse(curriculo.periodoAberto(LocalDate.of(2027, 1, 9)));
        assertFalse(curriculo.periodoAberto(LocalDate.of(2027, 1, 21)));
        curriculo.setStatus(StatusCurriculo.EM_PREPARACAO);
        assertFalse(curriculo.periodoAberto(LocalDate.of(2027, 1, 15)));
    }
}
