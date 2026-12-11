package com.cobranca.security;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;

import org.junit.jupiter.api.Test;

class LoginRateLimiterTest {

    /** Relógio controlável. */
    static class Relogio extends Clock {
        Instant agora = Instant.parse("2026-01-01T00:00:00Z");
        @Override public ZoneOffset getZone() { return ZoneOffset.UTC; }
        @Override public Clock withZone(java.time.ZoneId z) { return this; }
        @Override public Instant instant() { return agora; }
        void avancar(Duration d) { agora = agora.plus(d); }
    }

    @Test
    void bloqueiaAposCincoFalhas() {
        var l = new LoginRateLimiter(new Relogio());
        for (int i = 0; i < 4; i++) {
            l.registrarFalha("1.1.1.1");
            assertThat(l.bloqueado("1.1.1.1")).isFalse();
        }
        l.registrarFalha("1.1.1.1");
        assertThat(l.bloqueado("1.1.1.1")).isTrue();
    }

    @Test
    void chavesSaoIndependentes() {
        var l = new LoginRateLimiter(new Relogio());
        for (int i = 0; i < 5; i++) l.registrarFalha("1.1.1.1");
        assertThat(l.bloqueado("1.1.1.1")).isTrue();
        assertThat(l.bloqueado("2.2.2.2")).isFalse();
    }

    @Test
    void liberaDepoisDaJanela() {
        var r = new Relogio();
        var l = new LoginRateLimiter(r);
        for (int i = 0; i < 5; i++) l.registrarFalha("1.1.1.1");
        r.avancar(Duration.ofMinutes(9));
        assertThat(l.bloqueado("1.1.1.1")).isTrue();
        r.avancar(Duration.ofMinutes(2));
        assertThat(l.bloqueado("1.1.1.1")).isFalse();
    }

    @Test
    void loginComSucessoZeraAsFalhas() {
        var l = new LoginRateLimiter(new Relogio());
        for (int i = 0; i < 5; i++) l.registrarFalha("1.1.1.1");
        l.limparChave("1.1.1.1");
        assertThat(l.bloqueado("1.1.1.1")).isFalse();
    }

    @Test
    void naoCresceAlemDoTeto() {
        var l = new LoginRateLimiter(new Relogio());
        for (int i = 0; i < LoginRateLimiter.MAX_CHAVES + 50; i++) l.registrarFalha("ip-" + i);
        // chaves novas além do teto são ignoradas (memória protegida), as antigas continuam valendo
        assertThat(l.bloqueado("ip-" + (LoginRateLimiter.MAX_CHAVES + 10))).isFalse();
        for (int i = 0; i < 4; i++) l.registrarFalha("ip-0");
        assertThat(l.bloqueado("ip-0")).isTrue();
    }
}
