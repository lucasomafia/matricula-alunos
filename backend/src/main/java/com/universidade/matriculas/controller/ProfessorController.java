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

import com.universidade.matriculas.dto.ProfessorRequest;
import com.universidade.matriculas.dto.ProfessorResponse;
import com.universidade.matriculas.model.Professor;
import com.universidade.matriculas.service.ProfessorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/professores")
@PreAuthorize("hasRole('SECRETARIA')")
public class ProfessorController {

    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    @GetMapping
    public List<ProfessorResponse> listar() {
        return professorService.listar().stream().map(ProfessorResponse::de).toList();
    }

    @GetMapping("/{id}")
    public ProfessorResponse buscar(@PathVariable String id) {
        return ProfessorResponse.de(professorService.buscar(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProfessorResponse criar(@Valid @RequestBody ProfessorRequest requisicao) {
        return ProfessorResponse.de(professorService.salvar(paraProfessor(null, requisicao), requisicao.senha()));
    }

    @PutMapping("/{id}")
    public ProfessorResponse atualizar(@PathVariable String id, @Valid @RequestBody ProfessorRequest requisicao) {
        return ProfessorResponse.de(professorService.salvar(paraProfessor(id, requisicao), requisicao.senha()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable String id) {
        professorService.excluir(id);
    }

    private Professor paraProfessor(String id, ProfessorRequest requisicao) {
        Professor professor = new Professor();
        professor.setId(id);
        professor.setNome(requisicao.nome());
        professor.setLogin(requisicao.login());
        return professor;
    }
}
