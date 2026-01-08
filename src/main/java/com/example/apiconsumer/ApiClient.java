package com.example.apiconsumer;

import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import java.util.List;

@Service
public class ApiClient {

    private final RestClient restClient;
    private final ExtractMessage extract = new ExtractMessage();

    public ApiClient(RestClient restClient) {this.restClient = restClient;}

    public GitHubRepo[] getGitHub(final String login) {
        try{
            return restClient
                    .get()
                    .uri("/users/{login}/repos", login)
                    .retrieve()
                    .body(GitHubRepo[].class);
        } catch (HttpClientErrorException.NotFound e){
            String raw = e.getResponseBodyAsString();
            String msg = extract.extractMessage(raw);
            throw new GitHubUserNotFoundException(msg);
        }
    }

    public GitHubBranch[] getBranches(final String login,  final String repoName) {
        try{
            return restClient
                    .get()
                    .uri("/repos/{login}/{repoName}/branches", login, repoName)
                    .retrieve()
                    .body(GitHubBranch[].class);
        } catch (HttpClientErrorException.NotFound e){
            String raw = e.getResponseBodyAsString();
            String msg = extract.extractMessage(raw);
            throw new GitHubUserNotFoundException(msg);
        }
    }

}
