package com.universidade.matriculas.model;

public enum TipoMatricula {
    /** 1ª opção. */
    OBRIGATORIA(4),
    /** Alternativa. */
    OPTATIVA(2);

    private final int limite;

    TipoMatricula(int limite) { this.limite = limite; }

    public int limite() { return limite; }
}
