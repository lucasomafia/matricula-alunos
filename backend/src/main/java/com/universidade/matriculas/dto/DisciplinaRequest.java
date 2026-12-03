package com.universidade.matriculas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record DisciplinaRequest(
        @NotBlank String codigo,
        @NotBlank String nome,
        @Positive int creditos,
        @PositiveOrZero double valor,
        @NotBlank String cursoId,
        String professorId) { }
