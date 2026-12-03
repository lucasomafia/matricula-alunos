package com.universidade.matriculas.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.universidade.matriculas.dto.AlunoResponse;
import com.universidade.matriculas.model.Disciplina;
import com.universidade.matriculas.security.UsuarioAutenticado;
import com.universidade.matriculas.service.DisciplinaService;
import com.universidade.matriculas.service.MatriculaService;

@RestController
@RequestMapping("/api/professor")
@PreAuthorize("hasRole('PROFESSOR')")
public class AreaProfessorController {

    private final DisciplinaService disciplinaService;
    private final MatriculaService matriculaService;

    public AreaProfessorController(DisciplinaService disciplinaService, MatriculaService matriculaService) {
        this.disciplinaService = disciplinaService;
        this.matriculaService = matriculaService;
    }

    @GetMapping("/disciplinas")
    public List<Disciplina> minhasDisciplinas() {
        return disciplinaService.listarPorProfessor(UsuarioAutenticado.id());
    }

    @GetMapping("/disciplinas/{disciplinaId}/alunos")
    public List<AlunoResponse> alunosMatriculados(@PathVariable String disciplinaId, @RequestParam String curriculoId) {
        return matriculaService.listarAlunosDaDisciplina(UsuarioAutenticado.id(), curriculoId, disciplinaId)
                .stream().map(AlunoResponse::de).toList();
    }
}
