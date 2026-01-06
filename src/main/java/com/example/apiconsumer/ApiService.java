package com.example.apiconsumer;

import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class ApiService {

    private final ApiClient apiClient;

    public ApiService(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public List<RepoResponse> getGitHubRepos(final String login) {
        GitHubRepo[] repos = apiClient.getGitHub(login);
        return Arrays.stream(repos)
                .filter(e -> e.fork() == false)
                .map(e -> {
                    GitHubBranch[] branches = apiClient.getBranches(e.owner().login(), e.name());

                    List<BranchInfo> result = Arrays.stream(branches)
                            .map(y -> new BranchInfo(y.name(), y.commit().sha()))
                            .toList();

                    return new RepoResponse(e.name(), e.owner().login(), result);
                })
                .toList();
    }

}




