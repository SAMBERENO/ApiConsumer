package com.example.apiconsumer;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class ApiController {

    private final ApiService apiService;

    public ApiController(ApiService apiService) { this.apiService = apiService; }

    @GetMapping("/repos")
    public List<RepoResponse> getRepos(@RequestParam(name = "login") String login){
        return apiService.getGitHubRepos(login);
    }

}
