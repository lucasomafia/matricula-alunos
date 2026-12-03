package com.universidade.matriculas.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/** Notificação enviada ao sistema de cobranças após a inscrição do aluno no semestre. */
@Document("notificacoes_cobranca")
public class NotificacaoCobranca {

    @Id
    private String id;
    private String alunoId;
    private String nomeAluno;
    private String curriculoId;
    private String semestre;
    private List<ItemCobranca> itens = new ArrayList<>();
    private double valorTotal;
    private LocalDateTime dataHora;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getAlunoId() { return alunoId; }
    public void setAlunoId(String alunoId) { this.alunoId = alunoId; }
    public String getNomeAluno() { return nomeAluno; }
    public void setNomeAluno(String nomeAluno) { this.nomeAluno = nomeAluno; }
    public String getCurriculoId() { return curriculoId; }
    public void setCurriculoId(String curriculoId) { this.curriculoId = curriculoId; }
    public String getSemestre() { return semestre; }
    public void setSemestre(String semestre) { this.semestre = semestre; }
    public List<ItemCobranca> getItens() { return itens; }
    public void setItens(List<ItemCobranca> itens) { this.itens = itens; }
    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
}
