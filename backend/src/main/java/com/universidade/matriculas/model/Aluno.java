package com.universidade.matriculas.model;

import org.springframework.data.mongodb.core.mapping.Document;

@Document("alunos")
public class Aluno extends Usuario {

    /** Número de matrícula (RA) do aluno. */
    private String matricula;
    private String cursoId;

    @Override
    public Perfil getPerfil() { return Perfil.ALUNO; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
    public String getCursoId() { return cursoId; }
    public void setCursoId(String cursoId) { this.cursoId = cursoId; }
}
