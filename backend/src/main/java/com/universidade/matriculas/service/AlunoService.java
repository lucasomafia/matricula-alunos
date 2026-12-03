package com.universidade.matriculas.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.universidade.matriculas.exception.NaoEncontradoException;
import com.universidade.matriculas.exception.RegraNegocioException;
import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.repository.AlunoRepository;
import com.universidade.matriculas.repository.CursoRepository;
import com.universidade.matriculas.repository.MatriculaRepository;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;
    private final MatriculaRepository matriculaRepository;
    private final UsuarioService usuarioService;
    private final PasswordEncoder codificadorSenha;

    public AlunoService(AlunoRepository alunoRepository, CursoRepository cursoRepository,
            MatriculaRepository matriculaRepository, UsuarioService usuarioService, PasswordEncoder codificadorSenha) {
        this.alunoRepository = alunoRepository;
        this.cursoRepository = cursoRepository;
        this.matriculaRepository = matriculaRepository;
        this.usuarioService = usuarioService;
        this.codificadorSenha = codificadorSenha;
    }

    public List<Aluno> listar() {
        return alunoRepository.findAll();
    }

    public Aluno buscar(String id) {
        return alunoRepository.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Aluno não encontrado"));
    }

    public Aluno salvar(Aluno aluno, String senha) {
        if (!usuarioService.loginDisponivel(aluno.getLogin(), aluno.getId())) {
            throw new RegraNegocioException("Login já está em uso");
        }
        if (!cursoRepository.existsById(aluno.getCursoId())) {
            throw new RegraNegocioException("Curso informado não existe");
        }
        if (senha != null && !senha.isBlank()) {
            aluno.setSenha(codificadorSenha.encode(senha));
        } else if (aluno.getId() == null) {
            throw new RegraNegocioException("Senha é obrigatória");
        } else {
            aluno.setSenha(buscar(aluno.getId()).getSenha());
        }
        return alunoRepository.save(aluno);
    }

    public void excluir(String id) {
        buscar(id);
        if (matriculaRepository.existsByAlunoId(id)) {
            throw new RegraNegocioException("Aluno possui matrículas e não pode ser excluído");
        }
        alunoRepository.deleteById(id);
    }
}
