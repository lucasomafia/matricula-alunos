package com.universidade.matriculas.dto;

import com.universidade.matriculas.model.TipoMatricula;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MatriculaRequest(@NotBlank String disciplinaId, @NotNull TipoMatricula tipo) { }
