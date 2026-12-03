package com.universidade.matriculas.dto;

import jakarta.validation.constraints.NotBlank;

public record ProfessorRequest(@NotBlank String nome, @NotBlank String login, String senha) { }
