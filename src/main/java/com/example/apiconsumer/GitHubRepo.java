package com.example.apiconsumer;

public record GitHubRepo(
        String name,
        boolean fork,
        Owner owner
) {
    public record Owner(String login) {}
}

