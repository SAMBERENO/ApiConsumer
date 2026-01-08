package com.example.apiconsumer;

public class GitHubUserNotFoundException extends ApiException {

    public GitHubUserNotFoundException(String message) {
        super(404, message);
    }
}
