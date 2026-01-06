package com.example.apiconsumer;

public record GitHubBranch(
        String name,
        Commit commit
) {
    public record Commit(String sha){}
}


