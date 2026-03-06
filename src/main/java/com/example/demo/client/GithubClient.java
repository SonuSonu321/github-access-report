package com.example.demo.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class GithubClient {

    @Value("${github.token}")
    private String token;

    private final RestTemplate restTemplate = new RestTemplate();

    public List<Map<String, Object>> getRepositories(String org) {

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<List> response = restTemplate.exchange(
                "https://api.github.com/users/" + org + "/repos",
                HttpMethod.GET,
                entity,
                List.class
        );

        return response.getBody();
    }

    public List<Map<String, Object>> getCollaborators(String org, String repo) {

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<List> response = restTemplate.exchange(
                "https://api.github.com/repos/" + org + "/" + repo + "/collaborators",
                HttpMethod.GET,
                entity,
                List.class
        );

        return response.getBody();
    }
}