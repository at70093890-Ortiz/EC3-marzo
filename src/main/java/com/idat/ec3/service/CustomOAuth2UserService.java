package com.idat.ec3.service;

import com.idat.ec3.entity.Usuario;
import com.idat.ec3.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest request) {

        OAuth2User user = super.loadUser(request);

        String githubId = user.getAttribute("id").toString();
        String username = user.getAttribute("login");

        Usuario usuario = usuarioRepository.findByGithubId(githubId)
                .orElseGet(Usuario::new);

        usuario.setGithubId(githubId);
        usuario.setUsername(username);
        usuario.setEmail(user.getAttribute("email"));
        usuario.setAvatarUrl(user.getAttribute("avatar_url"));
        usuario.setAccessToken(request.getAccessToken().getTokenValue());
        usuario.setAuthProvider(Usuario.AuthProvider.GITHUB);
        usuario.setRole(Usuario.Role.ROLE_USER);

        usuarioRepository.save(usuario);

        return user;
    }
}