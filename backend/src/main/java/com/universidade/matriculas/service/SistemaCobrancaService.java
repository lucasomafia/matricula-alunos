package com.universidade.matriculas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.model.Curriculo;
import com.universidade.matriculas.model.Matricula;
import com.universidade.matriculas.model.NotificacaoCobranca;

@Service
public class SistemaCobrancaService implements SistemaCobranca {

    @Override
    public NotificacaoCobranca notificar(Aluno aluno, Curriculo curriculo, List<Matricula> matriculasAtivas) {
        throw new UnsupportedOperationException("Não implementado");
    }
}
