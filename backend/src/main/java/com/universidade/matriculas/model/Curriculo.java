package com.universidade.matriculas.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

/** Currículo gerado pela secretaria para um semestre. */
@Document("curriculos")
public class Curriculo {

    @Id
    private String id;
    @Indexed(unique = true)
    private String semestre;
    private PeriodoMatricula periodoMatricula;
    private StatusCurriculo status = StatusCurriculo.EM_PREPARACAO;
    private List<OfertaDisciplina> ofertas = new ArrayList<>();

    public boolean periodoAberto(LocalDate hoje) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public Optional<OfertaDisciplina> buscarOferta(String disciplinaId) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getSemestre() { return semestre; }
    public void setSemestre(String semestre) { this.semestre = semestre; }
    public PeriodoMatricula getPeriodoMatricula() { return periodoMatricula; }
    public void setPeriodoMatricula(PeriodoMatricula periodoMatricula) { this.periodoMatricula = periodoMatricula; }
    public StatusCurriculo getStatus() { return status; }
    public void setStatus(StatusCurriculo status) { this.status = status; }
    public List<OfertaDisciplina> getOfertas() { return ofertas; }
    public void setOfertas(List<OfertaDisciplina> ofertas) { this.ofertas = ofertas; }
}
