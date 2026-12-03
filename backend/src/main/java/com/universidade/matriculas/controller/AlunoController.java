package com.universidade.matriculas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.universidade.matriculas.dto.AlunoRequest;
import com.universidade.matriculas.dto.AlunoResponse;
import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.service.AlunoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/alunos")
@PreAuthorize("hasRole('SECRETARIA')")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @GetMapping
    public List<AlunoResponse> listar() {
        return alunoService.listar().stream().map(AlunoResponse::de).toList();
    }

    @GetMapping("/{id}")
    public AlunoResponse buscar(@PathVariable String id) {
        return AlunoResponse.de(alunoService.buscar(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AlunoResponse criar(@Valid @RequestBody AlunoRequest requisicao) {
        return AlunoResponse.de(alunoService.salvar(paraAluno(null, requisicao), requisicao.senha()));
    }

    @PutMapping("/{id}")
    public AlunoResponse atualizar(@PathVariable String id, @Valid @RequestBody AlunoRequest requisicao) {
        return AlunoResponse.de(alunoService.salvar(paraAluno(id, requisicao), requisicao.senha()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable String id) {
        alunoService.excluir(id);
    }

    private Aluno paraAluno(String id, AlunoRequest requisicao) {
        Aluno aluno = new Aluno();
        aluno.setId(id);
        aluno.setNome(requisicao.nome());
        aluno.setLogin(requisicao.login());
        aluno.setMatricula(requisicao.matricula());
        aluno.setCursoId(requisicao.cursoId());
        return aluno;
    }
}
