package com.culturetxt.ai_service.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ChatService {

    private final WebClient client = WebClient.create("http://localhost:11434");
    private final ConcurrentHashMap<String, Flux<String>> conversationStreams =
            new ConcurrentHashMap<>();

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

    public String askStream(String message) {
        String conversationId = UUID.randomUUID().toString();
        Flux<String> stream = client.post()
                .uri("/v1/chat/completions")
                .bodyValue(Map.of(
                        "model", "phi3:mini",
                        "stream", true,
                        "messages", List.of(
                                Map.of("role", "user", "content", message)
                        )
                ))
                .retrieve()
                .bodyToFlux(String.class)
                .share();
        conversationStreams.put(conversationId, stream);
        return conversationId;
    }

    public Flux<String> getStream(String conversationId) {
        Flux<String> stream = conversationStreams.get(conversationId);
        if (stream == null) {
            return Flux.error(new IllegalArgumentException("Invalid conversationId"));
        }
        return stream;
    }
}