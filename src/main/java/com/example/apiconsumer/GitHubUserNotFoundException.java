package com.example.apiconsumer;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

public class GitHubUserNotFoundException extends ApiException {

    public GitHubUserNotFoundException(String message) {
        super(404, message);
    }
}
