package com.example.demo.service;

import com.example.demo.client.GithubClient;
import com.example.demo.model.UserAccess;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.StreamSupport;

@Service
public class GithubService {

    private final GithubClient githubClient;

    public GithubService(GithubClient githubClient) {
        this.githubClient = githubClient;
    }

    public List<UserAccess> generateAccessReport(String org) {

        Map<String, List<String>> userRepoMap = new ConcurrentHashMap<>();

        try {

            JsonNode repos = githubClient.getRepositories(org);

            StreamSupport.stream(repos.spliterator(), true)
                    .forEach(repo -> {

                        String repoName = repo.get("name").asText();

                        try {

                            JsonNode collaborators =
                                    githubClient.getCollaborators(org, repoName);

                            for (JsonNode user : collaborators) {

                                String username = user.get("login").asText();

                                userRepoMap
                                        .computeIfAbsent(username,
                                                k -> new ArrayList<>())
                                        .add(repoName);
                            }

                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                    });

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error fetching GitHub data: " + e.getMessage());
        }

        List<UserAccess> result = new ArrayList<>();

        userRepoMap.forEach((user, reposList) ->
                result.add(new UserAccess(user, reposList)));

        return result;
    }
}