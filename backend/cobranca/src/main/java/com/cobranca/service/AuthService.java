package com.cobranca.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cobranca.dto.LoginRequestDTO;
import com.cobranca.dto.LoginResponseDTO;
import com.cobranca.dto.RegistroUsuarioDTO;
import com.cobranca.exception.BusinessException;
import com.cobranca.model.Usuarios;
import com.cobranca.repository.UsuariosRepository;
import com.cobranca.security.JwtUtil;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final UsuariosRepository usuariosRepository;

    public AuthService(AuthenticationManager authenticationManager,
                       JwtUtil jwtUtil,
                       PasswordEncoder passwordEncoder,
                       UsuariosRepository usuariosRepository) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
        this.usuariosRepository = usuariosRepository;
    }

    public LoginResponseDTO autenticar(LoginRequestDTO request) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getLogin(), request.getSenha()));
        SecurityContextHolder.getContext().setAuthentication(auth);
        String token = jwtUtil.generate(request.getLogin());
        return new LoginResponseDTO(token, "Bearer", request.getLogin());
    }

    public Usuarios registrar(RegistroUsuarioDTO dto) {
        if (usuariosRepository.existsByLogin(dto.getLogin())) {
            throw new BusinessException("Login já está em uso.");
        }
        Usuarios usuario = new Usuarios();
        usuario.setLogin(dto.getLogin());
        usuario.setSenhaHash(passwordEncoder.encode(dto.getSenha()));
        usuario.setPerfil(dto.getPerfil() == null ? "OPERADOR" : dto.getPerfil());
        return usuariosRepository.save(usuario);
    }
}
