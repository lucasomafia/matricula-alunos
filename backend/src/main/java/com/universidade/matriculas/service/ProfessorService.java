package com.universidade.matriculas.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.universidade.matriculas.exception.NaoEncontradoException;
import com.universidade.matriculas.exception.RegraNegocioException;
import com.universidade.matriculas.model.Professor;
import com.universidade.matriculas.repository.DisciplinaRepository;
import com.universidade.matriculas.repository.ProfessorRepository;

@Service
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final UsuarioService usuarioService;
    private final PasswordEncoder codificadorSenha;

    public ProfessorService(ProfessorRepository professorRepository, DisciplinaRepository disciplinaRepository,
            UsuarioService usuarioService, PasswordEncoder codificadorSenha) {
        this.professorRepository = professorRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.usuarioService = usuarioService;
        this.codificadorSenha = codificadorSenha;
    }

    public List<Professor> listar() {
        return professorRepository.findAll();
    }

    public Professor buscar(String id) {
        return professorRepository.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Professor não encontrado"));
    }

    public Professor salvar(Professor professor, String senha) {
        if (!usuarioService.loginDisponivel(professor.getLogin(), professor.getId())) {
            throw new RegraNegocioException("Login já está em uso");
        }
        if (senha != null && !senha.isBlank()) {
            professor.setSenha(codificadorSenha.encode(senha));
        } else if (professor.getId() == null) {
            throw new RegraNegocioException("Senha é obrigatória");
        } else {
            professor.setSenha(buscar(professor.getId()).getSenha());
        }
        return professorRepository.save(professor);
    }

    public void excluir(String id) {
        buscar(id);
        if (disciplinaRepository.existsByProfessorId(id)) {
            throw new RegraNegocioException("Professor leciona disciplinas e não pode ser excluído");
        }
        professorRepository.deleteById(id);
    }
}
