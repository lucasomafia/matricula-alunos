package com.universidade.matriculas.model;

import java.time.LocalDate;

public class PeriodoMatricula {

    private LocalDate inicio;
    private LocalDate fim;

    public PeriodoMatricula() { }

    public PeriodoMatricula(LocalDate inicio, LocalDate fim) {
        this.inicio = inicio;
        this.fim = fim;
    }

    public boolean contem(LocalDate data) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public LocalDate getInicio() { return inicio; }
    public void setInicio(LocalDate inicio) { this.inicio = inicio; }
    public LocalDate getFim() { return fim; }
    public void setFim(LocalDate fim) { this.fim = fim; }
}
