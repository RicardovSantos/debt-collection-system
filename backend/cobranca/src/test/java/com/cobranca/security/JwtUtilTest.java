package com.cobranca.security;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

class JwtUtilTest {

    private JwtUtil jwtUtil;

    @BeforeEach
    void setUp() {
        jwtUtil = new JwtUtil();
        ReflectionTestUtils.setField(jwtUtil, "secret",
                "test-secret-key-at-least-32-characters-long-for-hmac");
        ReflectionTestUtils.setField(jwtUtil, "expiration", 86400000L);
    }

    @Test
    void generate_retornaTokenNaoVazio() {
        String token = jwtUtil.generate("usuario@teste.com");

        assertThat(token).isNotBlank();
    }

    @Test
    void extractLogin_retornaLoginCorreto() {
        String login = "usuario@teste.com";
        String token = jwtUtil.generate(login);

        assertThat(jwtUtil.extractLogin(token)).isEqualTo(login);
    }

    @Test
    void isValid_retornaTrue_paraTokenValido() {
        String token = jwtUtil.generate("usuario@teste.com");

        assertThat(jwtUtil.isValid(token)).isTrue();
    }

    @Test
    void isValid_retornaFalse_paraTokenInvalido() {
        assertThat(jwtUtil.isValid("token.invalido.qualquer")).isFalse();
    }

    @Test
    void isValid_retornaFalse_paraTokenVazio() {
        assertThat(jwtUtil.isValid("")).isFalse();
    }

    @Test
    void segredoCurtoOuAusenteImpedeAInicializacao() {
        var curto = new JwtUtil();
        ReflectionTestUtils.setField(curto, "secret", "curto");
        org.junit.jupiter.api.Assertions.assertThrows(IllegalStateException.class, curto::validarSegredo);

        var ausente = new JwtUtil();
        org.junit.jupiter.api.Assertions.assertThrows(IllegalStateException.class, ausente::validarSegredo);

        var trintaEUm = new JwtUtil();
        ReflectionTestUtils.setField(trintaEUm, "secret", "a".repeat(31));
        org.junit.jupiter.api.Assertions.assertThrows(IllegalStateException.class, trintaEUm::validarSegredo);

        var ok = new JwtUtil();
        ReflectionTestUtils.setField(ok, "secret", "a".repeat(32));
        ok.validarSegredo();
    }

    @Test
    void tokenAssinadoComOutroSegredoEhRecusado() {
        var outro = new JwtUtil();
        ReflectionTestUtils.setField(outro, "secret", "outro-segredo-com-mais-de-32-caracteres-aqui");
        ReflectionTestUtils.setField(outro, "expiration", 86400000L);
        assertThat(jwtUtil.isValid(outro.generate("x"))).isFalse();
    }

    @Test
    void tokenExpiradoEhRecusado() {
        var expirado = new JwtUtil();
        ReflectionTestUtils.setField(expirado, "secret", "test-secret-key-at-least-32-characters-long-for-hmac");
        ReflectionTestUtils.setField(expirado, "expiration", -1000L);
        assertThat(jwtUtil.isValid(expirado.generate("x"))).isFalse();
    }
}
