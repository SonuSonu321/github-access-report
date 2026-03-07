package com.example.demo.model;

import java.util.List;

public class UserAccess {

    private String username;
    private List<String> repositories;

    public UserAccess() {
    }

    public UserAccess(String username, List<String> repositories) {
        this.username = username;
        this.repositories = repositories;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<String> getRepositories() {
        return repositories;
    }

    public void setRepositories(List<String> repositories) {
        this.repositories = repositories;
    }
}