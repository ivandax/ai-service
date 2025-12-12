package com.culturetxt.ai_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/chat")
public class ChatController {

    @RequestMapping(value = "/test", method = RequestMethod.GET)
    @ResponseStatus(HttpStatus.OK)
    public Map<String, String> authTest() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "AI Service is up and running!");
        response.put("timestamp", new Date().toString());
        return response;
    }

    @RequestMapping(value = "/ask", method = RequestMethod.GET)
    @ResponseStatus(HttpStatus.OK)
    public Map<String, String> ask() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "This is a protected endpoint. You are authenticated!");
        response.put("timestamp", new Date().toString());
        return response;
    }
}
