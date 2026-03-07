package com.example.demo.controller;

import com.example.demo.model.UserAccess;
import com.example.demo.service.GithubService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/github")
public class GithubController {

    private final GithubService githubService;

    public GithubController(GithubService githubService) {
        this.githubService = githubService;
    }

    @GetMapping("/report/{org}")
    public List<UserAccess> getAccessReport(@PathVariable String org) {

        return githubService.generateAccessReport(org);
    }
}