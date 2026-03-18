package com.idat.ec3.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@RestController
@RequestMapping("/api/github")
@RequiredArgsConstructor
public class GitHubController {

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/repositorios")
    public List<Map<String, Object>> repos(
            @RegisteredOAuth2AuthorizedClient("github") OAuth2AuthorizedClient client) {

        String token = client.getAccessToken().getTokenValue();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        ResponseEntity<Map[]> response = restTemplate.exchange(
                "https://api.github.com/user/repos",
                HttpMethod.GET,
                new HttpEntity<>(headers),
                Map[].class
        );

        return Arrays.asList(response.getBody());
    }

    @GetMapping("/repositorio/{nombre}")
    public Map<String, Object> repo(
            @PathVariable String nombre,
            @RegisteredOAuth2AuthorizedClient("github") OAuth2AuthorizedClient client) {

        String token = client.getAccessToken().getTokenValue();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        ResponseEntity<Map> response = restTemplate.exchange(
                "https://api.github.com/repos/{owner}/{repo}",
                HttpMethod.GET,
                new HttpEntity<>(headers),
                Map.class,
                Map.of("owner", "at70093890-Ortiz", "repo", nombre)
        );

        return response.getBody();
    }
}