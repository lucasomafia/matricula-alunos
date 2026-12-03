package com.universidade.matriculas.model;

import org.springframework.data.mongodb.core.mapping.Document;

@Document("secretarios")
public class Secretario extends Usuario {

    @Override
    public Perfil getPerfil() { return Perfil.SECRETARIA; }
}
