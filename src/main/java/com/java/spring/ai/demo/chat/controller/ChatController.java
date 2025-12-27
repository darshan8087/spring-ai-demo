package com.java.spring.ai.demo.chat.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

  @Autowired
  private ChatClient chatClient;

  @GetMapping("/chat")
  public ResponseEntity<String> getResponseFromOpenAi(
      @RequestParam(value = "question", required = true) String question) {
    var aiResponse = chatClient.prompt(question).call().content();
    return ResponseEntity.ok(aiResponse);
  }

}
