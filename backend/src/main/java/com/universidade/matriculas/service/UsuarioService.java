package com.universidade.matriculas.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.universidade.matriculas.model.Usuario;

@Service
public class UsuarioService {

    public Optional<Usuario> buscarPorLogin(String login) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public boolean loginDisponivel(String login, String idAtual) {
        throw new UnsupportedOperationException("Não implementado");
    }
}
