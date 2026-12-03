package com.universidade.matriculas.dto;

import com.universidade.matriculas.model.Perfil;

public record UsuarioLogado(String id, String nome, String login, Perfil perfil) { }
