package com.example.apiconsumer;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

public record ErrorResponse(int status, String message) {}
