package com.cobranca.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cobranca.dto.LoginRequestDTO;
import com.cobranca.dto.LoginResponseDTO;
import com.cobranca.dto.RegistroUsuarioDTO;
import com.cobranca.dto.UsuarioRespostaDTO;
import com.cobranca.exception.TooManyRequestsException;
import com.cobranca.model.Usuarios;
import com.cobranca.security.LoginRateLimiter;
import com.cobranca.service.AuthService;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final LoginRateLimiter limiter;

    public AuthController(AuthService authService, LoginRateLimiter limiter) {
        this.authService = authService;
        this.limiter = limiter;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO request, HttpServletRequest http) {
        String chave = http.getRemoteAddr();
        if (limiter.bloqueado(chave)) {
            throw new TooManyRequestsException("Muitas tentativas. Tente novamente em alguns minutos.");
        }
        try {
            LoginResponseDTO resposta = authService.autenticar(request);
            limiter.limparChave(chave);
            return ResponseEntity.ok(resposta);
        } catch (AuthenticationException e) {
            limiter.registrarFalha(chave);
            throw new BadCredentialsException("Login ou senha inválidos.");
        }
    }

    /** Somente ADMIN (regra no SecurityConfig). Não existe cadastro público. */
    @PostMapping("/registrar")
    public ResponseEntity<UsuarioRespostaDTO> registrar(@Valid @RequestBody RegistroUsuarioDTO dto) {
        Usuarios u = authService.registrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new UsuarioRespostaDTO(u.getIdUsuario(), u.getLogin(), u.getPerfil()));
    }
}
