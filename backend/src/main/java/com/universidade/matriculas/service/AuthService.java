package com.universidade.matriculas.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.universidade.matriculas.dto.TokenResponse;
import com.universidade.matriculas.exception.CredenciaisInvalidasException;
import com.universidade.matriculas.model.Usuario;
import com.universidade.matriculas.security.GeradorToken;

@Service
public class AuthService {

    private final UsuarioService usuarioService;
    private final PasswordEncoder codificadorSenha;
    private final GeradorToken geradorToken;

    public AuthService(UsuarioService usuarioService, PasswordEncoder codificadorSenha, GeradorToken geradorToken) {
        this.usuarioService = usuarioService;
        this.codificadorSenha = codificadorSenha;
        this.geradorToken = geradorToken;
    }

    public TokenResponse login(String login, String senha) {
        Usuario usuario = usuarioService.buscarPorLogin(login)
                .filter(encontrado -> codificadorSenha.matches(senha, encontrado.getSenha()))
                .orElseThrow(CredenciaisInvalidasException::new);
        return new TokenResponse(geradorToken.gerar(usuario), usuario.getId(), usuario.getNome(),
                usuario.getLogin(), usuario.getPerfil());
    }
}
