package com.universidade.matriculas.service;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.model.Curriculo;
import com.universidade.matriculas.model.Disciplina;
import com.universidade.matriculas.model.ItemCobranca;
import com.universidade.matriculas.model.Matricula;
import com.universidade.matriculas.model.NotificacaoCobranca;
import com.universidade.matriculas.repository.DisciplinaRepository;
import com.universidade.matriculas.repository.NotificacaoCobrancaRepository;

@Service
public class SistemaCobrancaService implements SistemaCobranca {

    private static final Logger LOG = LoggerFactory.getLogger(SistemaCobrancaService.class);

    private final NotificacaoCobrancaRepository notificacaoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final Clock relogio;

    public SistemaCobrancaService(NotificacaoCobrancaRepository notificacaoRepository,
            DisciplinaRepository disciplinaRepository, Clock relogio) {
        this.notificacaoRepository = notificacaoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.relogio = relogio;
    }

    @Override
    public NotificacaoCobranca notificar(Aluno aluno, Curriculo curriculo, List<Matricula> matriculasAtivas) {
        List<ItemCobranca> itens = matriculasAtivas.stream()
                .map(matricula -> {
                    Disciplina disciplina = disciplinaRepository.findById(matricula.getDisciplinaId()).orElseThrow();
                    return new ItemCobranca(disciplina.getId(), disciplina.getNome(), disciplina.getValor());
                })
                .toList();
        NotificacaoCobranca notificacao = new NotificacaoCobranca();
        notificacao.setAlunoId(aluno.getId());
        notificacao.setNomeAluno(aluno.getNome());
        notificacao.setCurriculoId(curriculo.getId());
        notificacao.setSemestre(curriculo.getSemestre());
        notificacao.setItens(itens);
        notificacao.setValorTotal(itens.stream().mapToDouble(ItemCobranca::getValor).sum());
        notificacao.setDataHora(LocalDateTime.now(relogio));
        LOG.info("Sistema de cobranças notificado: aluno={} semestre={} valor={}",
                aluno.getLogin(), curriculo.getSemestre(), notificacao.getValorTotal());
        return notificacaoRepository.save(notificacao);
    }
}
