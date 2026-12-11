package com.cobranca.security;

import java.time.Clock;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Limita tentativas de login erradas por chave (IP). Em memória: reinicia com o processo
 * e não é compartilhado entre réplicas. Para várias instâncias, use Redis ou o proxy.
 */
@Component
public class LoginRateLimiter {

    static final int MAX_FALHAS = 5;
    static final long JANELA_MS = 10 * 60_000L;
    static final int MAX_CHAVES = 10_000;

    private final Clock clock;
    private final Map<String, Deque<Long>> falhas = new HashMap<>();

    @Autowired
    public LoginRateLimiter() {
        this(Clock.systemUTC());
    }

    LoginRateLimiter(Clock clock) {
        this.clock = clock;
    }

    public synchronized boolean bloqueado(String chave) {
        Deque<Long> fila = falhas.get(chave);
        if (fila == null) {
            return false;
        }
        limpar(fila);
        if (fila.isEmpty()) {
            falhas.remove(chave);
            return false;
        }
        return fila.size() >= MAX_FALHAS;
    }

    public synchronized void registrarFalha(String chave) {
        if (falhas.size() >= MAX_CHAVES && !falhas.containsKey(chave)) {
            falhas.values().forEach(this::limpar);
            falhas.values().removeIf(Deque::isEmpty);
            if (falhas.size() >= MAX_CHAVES) {
                return; // memória protegida: não cresce além do teto
            }
        }
        falhas.computeIfAbsent(chave, k -> new ArrayDeque<>()).addLast(clock.millis());
    }

    public synchronized void limparChave(String chave) {
        falhas.remove(chave);
    }

    private void limpar(Deque<Long> fila) {
        long corte = clock.millis() - JANELA_MS;
        while (!fila.isEmpty() && fila.peekFirst() < corte) {
            fila.removeFirst();
        }
    }
}
