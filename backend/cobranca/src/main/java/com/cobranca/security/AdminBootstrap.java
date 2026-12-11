package com.cobranca.security;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.cobranca.model.Usuarios;
import com.cobranca.repository.UsuariosRepository;

/**
 * Cria o primeiro administrador a partir de variáveis de ambiente, só quando não existe nenhum usuário.
 * Não há senha padrão: sem ADMIN_LOGIN e ADMIN_PASSWORD (mín. 10 caracteres) nada é criado.
 */
@Component
public class AdminBootstrap implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(AdminBootstrap.class);

    private final UsuariosRepository usuarios;
    private final PasswordEncoder encoder;
    private final String login;
    private final String senha;

    public AdminBootstrap(UsuariosRepository usuarios, PasswordEncoder encoder,
                          @Value("${app.bootstrap.admin-login:}") String login,
                          @Value("${app.bootstrap.admin-password:}") String senha) {
        this.usuarios = usuarios;
        this.encoder = encoder;
        this.login = login;
        this.senha = senha;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (usuarios.count() > 0) {
            return;
        }
        if (login.isBlank() || senha.length() < 10) {
            log.warn("Nenhum usuário cadastrado. Defina ADMIN_LOGIN e ADMIN_PASSWORD (mín. 10 caracteres) para criar o primeiro administrador.");
            return;
        }
        Usuarios admin = new Usuarios();
        admin.setLogin(login.trim());
        admin.setSenhaHash(encoder.encode(senha));
        admin.setPerfil("ADMIN");
        usuarios.save(admin);
        log.info("Administrador inicial criado.");
    }
}
