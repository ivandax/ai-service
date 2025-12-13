package com.culturetxt.ai_service.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
public class ChatService {

    private final WebClient client = WebClient.create("http://localhost:11434");

    public String ask(String message) {
        return client.post()
                .uri("/v1/chat/completions")
                .bodyValue(Map.of(
                        "model", "phi3:mini",
                        "messages", List.of(
                                Map.of("role", "user", "content", message)
                        )
                ))
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}