package com.universidade.matriculas.model;

public class ItemCobranca {

    private String disciplinaId;
    private String nomeDisciplina;
    private double valor;

    public ItemCobranca() { }

    public ItemCobranca(String disciplinaId, String nomeDisciplina, double valor) {
        this.disciplinaId = disciplinaId;
        this.nomeDisciplina = nomeDisciplina;
        this.valor = valor;
    }

    public String getDisciplinaId() { return disciplinaId; }
    public void setDisciplinaId(String disciplinaId) { this.disciplinaId = disciplinaId; }
    public String getNomeDisciplina() { return nomeDisciplina; }
    public void setNomeDisciplina(String nomeDisciplina) { this.nomeDisciplina = nomeDisciplina; }
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
}
