package com.cobranca.security;

import static org.assertj.core.api.Assertions.assertThat;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class SegurancaIntegracaoTest {

    @LocalServerPort int porta;
    @Autowired LoginRateLimiter limiter;

    private final HttpClient http = HttpClient.newHttpClient();
    private static final String ADMIN = "admin-teste";
    private static final String SENHA_ADMIN = "senha-admin-de-teste-1";

    @BeforeEach
    void limparLimitador() {
        limiter.limparChave("127.0.0.1");
        limiter.limparChave("0:0:0:0:0:0:0:1");
    }

    private HttpResponse<String> chamar(String metodo, String caminho, String token, String corpo) throws Exception {
        var b = HttpRequest.newBuilder(URI.create("http://localhost:" + porta + caminho))
                .header("Content-Type", "application/json");
        if (token != null) b.header("Authorization", "Bearer " + token);
        b.method(metodo, corpo == null ? HttpRequest.BodyPublishers.noBody() : HttpRequest.BodyPublishers.ofString(corpo));
        return http.send(b.build(), HttpResponse.BodyHandlers.ofString());
    }

    private String login(String usuario, String senha) throws Exception {
        var r = chamar("POST", "/api/auth/login", null, "{\"login\":\"" + usuario + "\",\"senha\":\"" + senha + "\"}");
        assertThat(r.statusCode()).as(r.body()).isEqualTo(200);
        Matcher m = Pattern.compile("\"token\":\"([^\"]+)\"").matcher(r.body());
        assertThat(m.find()).isTrue();
        return m.group(1);
    }

    private String tokenAdmin() throws Exception { return login(ADMIN, SENHA_ADMIN); }

    private String criarOperador(String nome) throws Exception {
        var r = chamar("POST", "/api/auth/registrar", tokenAdmin(),
                "{\"login\":\"" + nome + "\",\"senha\":\"senha-operador-1\"}");
        assertThat(r.statusCode()).as(r.body()).isEqualTo(201);
        return login(nome, "senha-operador-1");
    }

    @Test
    void rotasProtegidasExigemToken() throws Exception {
        for (String rota : new String[] {"/api/devedores", "/api/dividas", "/api/usuarios", "/api/empresas"}) {
            assertThat(chamar("GET", rota, null, null).statusCode()).as(rota).isEqualTo(401);
        }
        assertThat(chamar("GET", "/api/devedores", "token.invalido.aqui", null).statusCode()).isEqualTo(401);
    }

    @Test
    void naoExisteCadastroPublico() throws Exception {
        var r = chamar("POST", "/api/auth/registrar", null,
                "{\"login\":\"intruso\",\"senha\":\"senha-longa-123\",\"perfil\":\"ADMIN\"}");
        assertThat(r.statusCode()).isEqualTo(401);
    }

    @Test
    void operadorNaoCriaUsuarioNemSeTornaAdmin() throws Exception {
        String op = criarOperador("op-um");
        var r = chamar("POST", "/api/auth/registrar", op,
                "{\"login\":\"op-dois\",\"senha\":\"senha-longa-123\",\"perfil\":\"ADMIN\"}");
        assertThat(r.statusCode()).isEqualTo(403);
        assertThat(chamar("GET", "/api/usuarios", op, null).statusCode()).isEqualTo(403);
    }

    @Test
    void operadorNaoExclui_adminPode() throws Exception {
        String op = criarOperador("op-excluir");
        assertThat(chamar("DELETE", "/api/devedores/999999", op, null).statusCode()).isEqualTo(403);
        assertThat(chamar("DELETE", "/api/devedores/999999", tokenAdmin(), null).statusCode()).isNotEqualTo(403);
    }

    @Test
    void respostaDeUsuarioNuncaTrazHashDeSenha() throws Exception {
        var admin = tokenAdmin();
        var criado = chamar("POST", "/api/auth/registrar", admin,
                "{\"login\":\"sem-hash\",\"senha\":\"senha-operador-1\"}");
        assertThat(criado.statusCode()).isEqualTo(201);
        assertThat(criado.body()).doesNotContainIgnoringCase("senha").doesNotContain("$2a$");
        var lista = chamar("GET", "/api/usuarios", admin, null);
        assertThat(lista.statusCode()).isEqualTo(200);
        assertThat(lista.body()).doesNotContainIgnoringCase("senhaHash").doesNotContain("$2a$");
    }

    @Test
    void validaEntradaDoRegistro() throws Exception {
        var admin = tokenAdmin();
        assertThat(chamar("POST", "/api/auth/registrar", admin, "{\"login\":\"ab\",\"senha\":\"senha-longa-123\"}").statusCode()).isEqualTo(400);
        assertThat(chamar("POST", "/api/auth/registrar", admin, "{\"login\":\"valido1\",\"senha\":\"curta\"}").statusCode()).isEqualTo(400);
        assertThat(chamar("POST", "/api/auth/registrar", admin, "{\"login\":\"com espaco\",\"senha\":\"senha-longa-123\"}").statusCode()).isEqualTo(400);
        assertThat(chamar("POST", "/api/auth/registrar", admin, "{\"login\":\"valido2\",\"senha\":\"senha-longa-123\",\"perfil\":\"ROOT\"}").statusCode()).isEqualTo(400);
        assertThat(chamar("POST", "/api/auth/registrar", admin, "{\"login\":\"" + ADMIN + "\",\"senha\":\"senha-longa-123\"}").statusCode()).isEqualTo(409);
    }

    @Test
    void criacaoBrutaDeUsuarioFoiRemovida() throws Exception {
        var r = chamar("POST", "/api/usuarios", tokenAdmin(), "{\"login\":\"x\",\"senhaHash\":\"y\"}");
        assertThat(r.statusCode()).isIn(404, 405);
    }

    @Test
    void loginErradoDa401ESeisTentativasBloqueiam() throws Exception {
        for (int i = 0; i < 5; i++) {
            var r = chamar("POST", "/api/auth/login", null, "{\"login\":\"" + ADMIN + "\",\"senha\":\"errada-" + i + "\"}");
            assertThat(r.statusCode()).isEqualTo(401);
            assertThat(r.body()).doesNotContain("Usuário não encontrado");
        }
        // mesmo com a senha certa, está bloqueado
        var bloqueado = chamar("POST", "/api/auth/login", null, "{\"login\":\"" + ADMIN + "\",\"senha\":\"" + SENHA_ADMIN + "\"}");
        assertThat(bloqueado.statusCode()).isEqualTo(429);
    }

    @Test
    void usuarioInexistenteTemMesmaRespostaDeSenhaErrada() throws Exception {
        var a = chamar("POST", "/api/auth/login", null, "{\"login\":\"nao-existe\",\"senha\":\"qualquer-coisa\"}");
        var b = chamar("POST", "/api/auth/login", null, "{\"login\":\"" + ADMIN + "\",\"senha\":\"qualquer-coisa\"}");
        assertThat(a.statusCode()).isEqualTo(b.statusCode()).isEqualTo(401);
        assertThat(a.body().replaceAll("\"timestamp\":\"[^\"]+\"", "")).isEqualTo(b.body().replaceAll("\"timestamp\":\"[^\"]+\"", ""));
    }

    @Test
    void apenasHealthDoActuatorEhPublico() throws Exception {
        assertThat(chamar("GET", "/actuator/health", null, null).statusCode()).isEqualTo(200);
        assertThat(chamar("GET", "/actuator/env", null, null).statusCode()).isIn(401, 404);
        assertThat(chamar("GET", "/actuator/heapdump", null, null).statusCode()).isIn(401, 404);
        assertThat(chamar("GET", "/actuator/health", null, null).body()).doesNotContain("diskSpace");
    }
}
