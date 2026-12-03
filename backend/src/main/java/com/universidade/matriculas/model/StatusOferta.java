package com.universidade.matriculas.model;

public enum StatusOferta {
    /** Aceitando inscrições. */
    ABERTA,
    /** Atingiu 60 alunos: inscrições encerradas. */
    INSCRICOES_ENCERRADAS,
    /** Fim do período com 3 ou mais alunos: vai ocorrer no semestre. */
    ATIVA,
    /** Fim do período com menos de 3 alunos. */
    CANCELADA
}
