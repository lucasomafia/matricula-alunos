package com.universidade.matriculas.security;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;

import com.universidade.matriculas.dto.UsuarioLogado;
import com.universidade.matriculas.model.Perfil;

public final class UsuarioAutenticado {

    private UsuarioAutenticado() { }

    public static UsuarioLogado atual() {
        Jwt token = (Jwt) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return new UsuarioLogado(
                token.getSubject(),
                token.getClaimAsString("nome"),
                token.getClaimAsString("login"),
                Perfil.valueOf(token.getClaimAsString("perfil")));
    }

    public static String id() {
        return atual().id();
    }
}
