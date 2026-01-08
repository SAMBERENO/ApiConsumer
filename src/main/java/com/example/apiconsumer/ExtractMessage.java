package com.example.apiconsumer;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

public class ExtractMessage {

    public String extractMessage(String message) {
        try{
            ObjectMapper mapper = new ObjectMapper();
            JsonNode node = mapper.readTree(message);
            return node.path("message").asString();
        } catch (Exception e){
            throw new RuntimeException(e);
        }
    }

}
