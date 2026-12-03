package com.universidade.matriculas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.universidade.matriculas.dto.MatriculaRequest;
import com.universidade.matriculas.model.Matricula;
import com.universidade.matriculas.model.NotificacaoCobranca;
import com.universidade.matriculas.repository.NotificacaoCobrancaRepository;
import com.universidade.matriculas.security.UsuarioAutenticado;
import com.universidade.matriculas.service.MatriculaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/aluno")
@PreAuthorize("hasRole('ALUNO')")
public class AreaAlunoController {

    private final MatriculaService matriculaService;
    private final NotificacaoCobrancaRepository notificacaoRepository;

    public AreaAlunoController(MatriculaService matriculaService, NotificacaoCobrancaRepository notificacaoRepository) {
        this.matriculaService = matriculaService;
        this.notificacaoRepository = notificacaoRepository;
    }

    @GetMapping("/matriculas")
    public List<Matricula> minhasMatriculas(@RequestParam String curriculoId) {
        return matriculaService.listarDoAluno(UsuarioAutenticado.id(), curriculoId);
    }

    @PostMapping("/matriculas")
    @ResponseStatus(HttpStatus.CREATED)
    public Matricula matricular(@Valid @RequestBody MatriculaRequest requisicao) {
        return matriculaService.matricular(UsuarioAutenticado.id(), requisicao.disciplinaId(), requisicao.tipo());
    }

    @DeleteMapping("/matriculas/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelar(@PathVariable String id) {
        matriculaService.cancelar(UsuarioAutenticado.id(), id);
    }

    @GetMapping("/cobranca")
    public ResponseEntity<NotificacaoCobranca> cobranca(@RequestParam String curriculoId) {
        return ResponseEntity.of(notificacaoRepository
                .findFirstByAlunoIdAndCurriculoIdOrderByDataHoraDesc(UsuarioAutenticado.id(), curriculoId));
    }
}
