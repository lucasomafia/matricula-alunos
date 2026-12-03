package com.universidade.matriculas.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.universidade.matriculas.dto.LoginRequest;
import com.universidade.matriculas.dto.TokenResponse;
import com.universidade.matriculas.dto.UsuarioLogado;
import com.universidade.matriculas.security.UsuarioAutenticado;
import com.universidade.matriculas.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public TokenResponse login(@Valid @RequestBody LoginRequest requisicao) {
        return authService.login(requisicao.login(), requisicao.senha());
    }

    @GetMapping("/me")
    public UsuarioLogado usuarioLogado() {
        return UsuarioAutenticado.atual();
    }
}
