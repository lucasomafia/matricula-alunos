package com.universidade.matriculas.service;

import java.util.List;

import com.universidade.matriculas.model.Aluno;
import com.universidade.matriculas.model.Curriculo;
import com.universidade.matriculas.model.Matricula;
import com.universidade.matriculas.model.NotificacaoCobranca;

/** Integração com o sistema de cobranças da universidade. */
public interface SistemaCobranca {

    NotificacaoCobranca notificar(Aluno aluno, Curriculo curriculo, List<Matricula> matriculasAtivas);
}
