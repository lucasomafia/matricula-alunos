package com.universidade.matriculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("disciplinas")
public class Disciplina {

    @Id
    private String id;
    @Indexed(unique = true)
    private String codigo;
    private String nome;
    private int creditos;
    /** Valor cobrado do aluno no semestre. */
    private double valor;
    private String cursoId;
    private String professorId;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getCreditos() { return creditos; }
    public void setCreditos(int creditos) { this.creditos = creditos; }
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
    public String getCursoId() { return cursoId; }
    public void setCursoId(String cursoId) { this.cursoId = cursoId; }
    public String getProfessorId() { return professorId; }
    public void setProfessorId(String professorId) { this.professorId = professorId; }
}
