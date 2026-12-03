package com.universidade.matriculas.dto;

import jakarta.validation.constraints.NotBlank;

public record AlunoRequest(
        @NotBlank String nome,
        @NotBlank String login,
        String senha,
        @NotBlank String matricula,
        @NotBlank String cursoId) { }
