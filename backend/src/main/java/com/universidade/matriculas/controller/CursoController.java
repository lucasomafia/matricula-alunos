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

import com.universidade.matriculas.dto.CursoRequest;
import com.universidade.matriculas.model.Curso;
import com.universidade.matriculas.service.CursoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping
    public List<Curso> listar() {
        return cursoService.listar();
    }

    @GetMapping("/{id}")
    public Curso buscar(@PathVariable String id) {
        return cursoService.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('SECRETARIA')")
    public Curso criar(@Valid @RequestBody CursoRequest requisicao) {
        return cursoService.salvar(paraCurso(null, requisicao));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SECRETARIA')")
    public Curso atualizar(@PathVariable String id, @Valid @RequestBody CursoRequest requisicao) {
        return cursoService.salvar(paraCurso(id, requisicao));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('SECRETARIA')")
    public void excluir(@PathVariable String id) {
        cursoService.excluir(id);
    }

    private Curso paraCurso(String id, CursoRequest requisicao) {
        Curso curso = new Curso();
        curso.setId(id);
        curso.setNome(requisicao.nome());
        curso.setCreditos(requisicao.creditos());
        return curso;
    }
}
