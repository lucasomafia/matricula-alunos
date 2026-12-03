package com.universidade.matriculas.model;

import com.universidade.matriculas.exception.RegraNegocioException;

public class OfertaDisciplina {

    public static final int MIN_ALUNOS = 3;
    public static final int MAX_ALUNOS = 60;

    private String disciplinaId;
    private StatusOferta status = StatusOferta.ABERTA;
    private int inscritos;

    public OfertaDisciplina() { }

    public OfertaDisciplina(String disciplinaId) {
        this.disciplinaId = disciplinaId;
    }

    public boolean temVaga() {
        return status == StatusOferta.ABERTA && inscritos < MAX_ALUNOS;
    }

    public void registrarInscricao() {
        if (!temVaga()) {
            throw new RegraNegocioException("Inscrições encerradas: a disciplina atingiu o máximo de " + MAX_ALUNOS + " alunos");
        }
        inscritos++;
        if (inscritos >= MAX_ALUNOS) {
            status = StatusOferta.INSCRICOES_ENCERRADAS;
        }
    }

    public void registrarCancelamento() {
        if (inscritos > 0) {
            inscritos--;
        }
        if (status == StatusOferta.INSCRICOES_ENCERRADAS && inscritos < MAX_ALUNOS) {
            status = StatusOferta.ABERTA;
        }
    }

    public void encerrarPeriodo() {
        status = inscritos >= MIN_ALUNOS ? StatusOferta.ATIVA : StatusOferta.CANCELADA;
    }

    public String getDisciplinaId() { return disciplinaId; }
    public void setDisciplinaId(String disciplinaId) { this.disciplinaId = disciplinaId; }
    public StatusOferta getStatus() { return status; }
    public void setStatus(StatusOferta status) { this.status = status; }
    public int getInscritos() { return inscritos; }
    public void setInscritos(int inscritos) { this.inscritos = inscritos; }
}
