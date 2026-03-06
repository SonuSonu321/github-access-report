package com.example.demo.service;

import com.example.demo.client.GithubClient;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class GithubService {

    private final GithubClient githubClient;

    public GithubService(GithubClient githubClient) {
        this.githubClient = githubClient;
    }

    public Map<String, List<String>> generateReport(String org) {

        List<Map<String, Object>> repos = githubClient.getRepositories(org);

        Map<String, List<String>> userRepoMap = new HashMap<>();

        if (repos == null) return userRepoMap;

        for (Map<String, Object> repo : repos) {

            String repoName = repo.get("name").toString();

            List<Map<String, Object>> users =
                    githubClient.getCollaborators(org, repoName);

            if (users == null) continue;

            for (Map<String, Object> user : users) {

                String username = user.get("login").toString();

                userRepoMap
                        .computeIfAbsent(username, k -> new ArrayList<>())
                        .add(repoName);
            }
        }

        return userRepoMap;
    }
}