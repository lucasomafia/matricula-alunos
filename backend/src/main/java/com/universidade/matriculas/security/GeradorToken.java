package com.universidade.matriculas.security;

import java.time.Duration;
import java.time.Instant;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Component;

import com.universidade.matriculas.model.Usuario;

@Component
public class GeradorToken {

    private final JwtEncoder codificador;
    private final long expiracaoHoras;

    public GeradorToken(JwtEncoder codificador, @Value("${app.jwt.expiracao-horas}") long expiracaoHoras) {
        this.codificador = codificador;
        this.expiracaoHoras = expiracaoHoras;
    }

    public String gerar(Usuario usuario) {
        Instant agora = Instant.now();
        JwtClaimsSet dados = JwtClaimsSet.builder()
                .issuer("sistema-matriculas")
                .issuedAt(agora)
                .expiresAt(agora.plus(Duration.ofHours(expiracaoHoras)))
                .subject(usuario.getId())
                .claim("login", usuario.getLogin())
                .claim("nome", usuario.getNome())
                .claim("perfil", usuario.getPerfil().name())
                .build();
        JwsHeader cabecalho = JwsHeader.with(MacAlgorithm.HS256).build();
        return codificador.encode(JwtEncoderParameters.from(cabecalho, dados)).getTokenValue();
    }
}
