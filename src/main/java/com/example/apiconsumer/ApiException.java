package com.example.apiconsumer;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

public abstract class ApiException extends RuntimeException {

    private final int status;

        protected ApiException(int status, String message) {
        super(message);
        this.status = status;
    }

    public int getStatus() {
        return status;
    }
}
