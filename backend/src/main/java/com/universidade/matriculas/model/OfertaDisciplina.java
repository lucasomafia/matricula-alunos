package com.universidade.matriculas.model;

/** Disciplina oferecida em um currículo (semestre). */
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
        throw new UnsupportedOperationException("Não implementado");
    }

    public void registrarInscricao() {
        throw new UnsupportedOperationException("Não implementado");
    }

    public void registrarCancelamento() {
        throw new UnsupportedOperationException("Não implementado");
    }

    public void encerrarPeriodo() {
        throw new UnsupportedOperationException("Não implementado");
    }

    public String getDisciplinaId() { return disciplinaId; }
    public void setDisciplinaId(String disciplinaId) { this.disciplinaId = disciplinaId; }
    public StatusOferta getStatus() { return status; }
    public void setStatus(StatusOferta status) { this.status = status; }
    public int getInscritos() { return inscritos; }
    public void setInscritos(int inscritos) { this.inscritos = inscritos; }
}
