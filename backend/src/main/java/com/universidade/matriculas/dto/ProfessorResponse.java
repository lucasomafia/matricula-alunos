package com.universidade.matriculas.dto;

import com.universidade.matriculas.model.Professor;

public record ProfessorResponse(String id, String nome, String login) {

    public static ProfessorResponse de(Professor professor) {
        return new ProfessorResponse(professor.getId(), professor.getNome(), professor.getLogin());
    }
}
