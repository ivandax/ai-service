package com.culturetxt.ai_service.controller;

import com.culturetxt.ai_service.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/chat")
public class ChatController {

    @Autowired
    ChatService chatService;

    @RequestMapping(value = "/test", method = RequestMethod.GET)
    @ResponseStatus(HttpStatus.OK)
    public Map<String, String> authTest() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "AI Service is up and running!");
        response.put("timestamp", new Date().toString());
        return response;
    }

    @RequestMapping(value = "/test-protected", method = RequestMethod.GET)
    @ResponseStatus(HttpStatus.OK)
    public Map<String, String> testProtected() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "This is a protected endpoint. You are authenticated!");
        response.put("timestamp", new Date().toString());
        return response;
    }

    @RequestMapping(value = "/ask", method = RequestMethod.POST)
    @ResponseStatus(HttpStatus.OK)
    public String ask(@RequestBody Map<String, String> payload) {
        String message = payload.getOrDefault("message", "Hello, how are you?");
        return chatService.ask(message);
    }

    @RequestMapping(value = "/ask-stream", method = RequestMethod.POST)
    @ResponseStatus(HttpStatus.OK)
    public String askStream(@RequestBody Map<String, String> payload) {
        String message = payload.getOrDefault("message", "Hello, how are you?");
        return chatService.askStream(message);
    }

    @RequestMapping(
            value = "/get-stream",
            method = RequestMethod.GET,
            produces = "text/event-stream"
    )
    public Flux<String> getStream(@RequestParam("conversationId") String conversationId) {
        return chatService.getStream(conversationId);
    }
}
