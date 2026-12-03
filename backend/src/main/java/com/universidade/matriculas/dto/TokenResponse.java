package com.universidade.matriculas.dto;

import com.universidade.matriculas.model.Perfil;

public record TokenResponse(String token, String id, String nome, String login, Perfil perfil) { }
