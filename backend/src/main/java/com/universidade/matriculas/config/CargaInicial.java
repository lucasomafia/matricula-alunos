package com.universidade.matriculas.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.universidade.matriculas.model.Secretario;
import com.universidade.matriculas.repository.SecretarioRepository;

@Component
public class CargaInicial implements CommandLineRunner {

    private final SecretarioRepository secretarioRepository;
    private final PasswordEncoder codificadorSenha;
    private final String login;
    private final String senha;

    public CargaInicial(SecretarioRepository secretarioRepository, PasswordEncoder codificadorSenha,
            @Value("${app.seed.secretaria.login}") String login,
            @Value("${app.seed.secretaria.senha}") String senha) {
        this.secretarioRepository = secretarioRepository;
        this.codificadorSenha = codificadorSenha;
        this.login = login;
        this.senha = senha;
    }

    @Override
    public void run(String... argumentos) {
        if (secretarioRepository.count() == 0) {
            Secretario secretario = new Secretario();
            secretario.setNome("Secretaria Acadêmica");
            secretario.setLogin(login);
            secretario.setSenha(codificadorSenha.encode(senha));
            secretarioRepository.save(secretario);
        }
    }
}
