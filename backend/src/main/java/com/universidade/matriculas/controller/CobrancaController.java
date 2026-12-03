package com.universidade.matriculas.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.universidade.matriculas.model.NotificacaoCobranca;
import com.universidade.matriculas.repository.NotificacaoCobrancaRepository;

@RestController
@RequestMapping("/api/cobrancas")
@PreAuthorize("hasRole('SECRETARIA')")
public class CobrancaController {

    private final NotificacaoCobrancaRepository notificacaoRepository;

    public CobrancaController(NotificacaoCobrancaRepository notificacaoRepository) {
        this.notificacaoRepository = notificacaoRepository;
    }

    @GetMapping
    public List<NotificacaoCobranca> listar() {
        return notificacaoRepository.findAllByOrderByDataHoraDesc();
    }
}
