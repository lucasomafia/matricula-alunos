package com.universidade.matriculas.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.universidade.matriculas.model.Curriculo;

@Service
public class CurriculoService {

    public List<Curriculo> listar() {
        throw new UnsupportedOperationException("Não implementado");
    }

    public Curriculo buscar(String id) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public Optional<Curriculo> buscarComMatriculasAbertas() {
        throw new UnsupportedOperationException("Não implementado");
    }

    public Curriculo gerar(String semestre, List<String> disciplinaIds, LocalDate inicio, LocalDate fim) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public Curriculo atualizar(String id, String semestre, List<String> disciplinaIds, LocalDate inicio, LocalDate fim) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public Curriculo abrirPeriodo(String id) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public Curriculo encerrarPeriodo(String id) {
        throw new UnsupportedOperationException("Não implementado");
    }
}
