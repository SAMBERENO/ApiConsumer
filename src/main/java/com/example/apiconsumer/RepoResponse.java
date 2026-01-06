package com.example.apiconsumer;

import java.util.List;

public record RepoResponse(
        String name,
        String login,
        List<BranchInfo> branches
) {
}
