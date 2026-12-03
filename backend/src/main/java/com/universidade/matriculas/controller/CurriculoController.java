package com.universidade.matriculas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.universidade.matriculas.dto.CurriculoRequest;
import com.universidade.matriculas.model.Curriculo;
import com.universidade.matriculas.service.CurriculoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/curriculos")
public class CurriculoController {

    private final CurriculoService curriculoService;

    public CurriculoController(CurriculoService curriculoService) {
        this.curriculoService = curriculoService;
    }

    @GetMapping
    public List<Curriculo> listar() {
        return curriculoService.listar();
    }

    @GetMapping("/aberto")
    public ResponseEntity<Curriculo> aberto() {
        return ResponseEntity.of(curriculoService.buscarComMatriculasAbertas());
    }

    @GetMapping("/{id}")
    public Curriculo buscar(@PathVariable String id) {
        return curriculoService.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('SECRETARIA')")
    public Curriculo gerar(@Valid @RequestBody CurriculoRequest requisicao) {
        return curriculoService.gerar(requisicao.semestre(), requisicao.disciplinaIds(), requisicao.inicio(),
                requisicao.fim());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SECRETARIA')")
    public Curriculo atualizar(@PathVariable String id, @Valid @RequestBody CurriculoRequest requisicao) {
        return curriculoService.atualizar(id, requisicao.semestre(), requisicao.disciplinaIds(), requisicao.inicio(),
                requisicao.fim());
    }

    @PostMapping("/{id}/abrir")
    @PreAuthorize("hasRole('SECRETARIA')")
    public Curriculo abrirPeriodo(@PathVariable String id) {
        return curriculoService.abrirPeriodo(id);
    }

    @PostMapping("/{id}/encerrar")
    @PreAuthorize("hasRole('SECRETARIA')")
    public Curriculo encerrarPeriodo(@PathVariable String id) {
        return curriculoService.encerrarPeriodo(id);
    }
}
