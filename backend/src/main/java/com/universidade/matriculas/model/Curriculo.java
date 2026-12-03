package com.universidade.matriculas.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("curriculos")
public class Curriculo {

    @Id
    private String id;
    @Indexed(unique = true)
    private String semestre;
    private PeriodoMatricula periodoMatricula;
    private StatusCurriculo status = StatusCurriculo.EM_PREPARACAO;
    private List<OfertaDisciplina> ofertas = new ArrayList<>();
    @Version
    private Long versao;

    public boolean periodoAberto(LocalDate hoje) {
        return status == StatusCurriculo.MATRICULAS_ABERTAS && periodoMatricula.contem(hoje);
    }

    public Optional<OfertaDisciplina> buscarOferta(String disciplinaId) {
        return ofertas.stream().filter(oferta -> oferta.getDisciplinaId().equals(disciplinaId)).findFirst();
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
    public Long getVersao() { return versao; }
    public void setVersao(Long versao) { this.versao = versao; }
    public void setOfertas(List<OfertaDisciplina> ofertas) { this.ofertas = ofertas; }
}
