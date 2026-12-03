package com.universidade.matriculas.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.universidade.matriculas.model.Usuario;
import com.universidade.matriculas.repository.AlunoRepository;
import com.universidade.matriculas.repository.ProfessorRepository;
import com.universidade.matriculas.repository.SecretarioRepository;

@Service
public class UsuarioService {

    private final AlunoRepository alunoRepository;
    private final ProfessorRepository professorRepository;
    private final SecretarioRepository secretarioRepository;

    public UsuarioService(AlunoRepository alunoRepository, ProfessorRepository professorRepository,
            SecretarioRepository secretarioRepository) {
        this.alunoRepository = alunoRepository;
        this.professorRepository = professorRepository;
        this.secretarioRepository = secretarioRepository;
    }

    public Optional<Usuario> buscarPorLogin(String login) {
        Optional<Usuario> usuario = alunoRepository.findByLogin(login).map(Usuario.class::cast);
        if (usuario.isEmpty()) {
            usuario = professorRepository.findByLogin(login).map(Usuario.class::cast);
        }
        if (usuario.isEmpty()) {
            usuario = secretarioRepository.findByLogin(login).map(Usuario.class::cast);
        }
        return usuario;
    }

    public boolean loginDisponivel(String login, String idAtual) {
        return buscarPorLogin(login)
                .map(usuario -> usuario.getId().equals(idAtual))
                .orElse(true);
    }
}
