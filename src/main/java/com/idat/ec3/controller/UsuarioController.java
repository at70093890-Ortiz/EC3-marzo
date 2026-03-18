package com.idat.ec3.controller;

import com.idat.ec3.entity.Usuario;
import com.idat.ec3.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;

    @GetMapping("/perfil")
    public Object perfil(@AuthenticationPrincipal OAuth2User principal) {
        return principal.getAttributes();
    }

    @GetMapping("/lista")
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    @GetMapping("/login")
    public String login() {
        return "Ir a /oauth2/authorization/github para iniciar sesión";
    }
}