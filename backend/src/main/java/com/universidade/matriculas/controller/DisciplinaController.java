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

import com.universidade.matriculas.dto.DisciplinaRequest;
import com.universidade.matriculas.model.Disciplina;
import com.universidade.matriculas.service.DisciplinaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/disciplinas")
public class DisciplinaController {

    private final DisciplinaService disciplinaService;

    public DisciplinaController(DisciplinaService disciplinaService) {
        this.disciplinaService = disciplinaService;
    }

    @GetMapping
    public List<Disciplina> listar() {
        return disciplinaService.listar();
    }

    @GetMapping("/{id}")
    public Disciplina buscar(@PathVariable String id) {
        return disciplinaService.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('SECRETARIA')")
    public Disciplina criar(@Valid @RequestBody DisciplinaRequest requisicao) {
        return disciplinaService.salvar(paraDisciplina(null, requisicao));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SECRETARIA')")
    public Disciplina atualizar(@PathVariable String id, @Valid @RequestBody DisciplinaRequest requisicao) {
        return disciplinaService.salvar(paraDisciplina(id, requisicao));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('SECRETARIA')")
    public void excluir(@PathVariable String id) {
        disciplinaService.excluir(id);
    }

    private Disciplina paraDisciplina(String id, DisciplinaRequest requisicao) {
        Disciplina disciplina = new Disciplina();
        disciplina.setId(id);
        disciplina.setCodigo(requisicao.codigo());
        disciplina.setNome(requisicao.nome());
        disciplina.setCreditos(requisicao.creditos());
        disciplina.setValor(requisicao.valor());
        disciplina.setCursoId(requisicao.cursoId());
        disciplina.setProfessorId(requisicao.professorId());
        return disciplina;
    }
}
