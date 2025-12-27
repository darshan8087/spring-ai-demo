package com.java.spring.ai.demo.chat.controller;

import java.util.List;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.java.spring.ai.demo.chat.domain.LangaugeInfoResponse;
import com.java.spring.ai.demo.chat.service.ChatService;
import io.swagger.v3.oas.annotations.Operation;

@RestController
public class ChatController {

  /*
   * To summarize the key points for clarity:
   * 
   * User input prompts → converted into tokens.
   * 
   * Tokens → passed to the neural network.
   * 
   * Neural network predicts next tokens → generates response.
   * 
   * Pricing depends on total tokens (input + output).
   */

  @Autowired
  private ChatClient chatClient;

  @Autowired
  private ChatService chatService;

  @GetMapping("/chat")
  @Operation(summary = "Basic AI API")
  public ResponseEntity<String> getResponseFromOpenAi(
      @RequestParam(value = "question", required = true) String question) {
    var aiResponse = chatClient.prompt(question).call().content();
    return ResponseEntity.ok(aiResponse);
  }

  @GetMapping("/chat/by/prompts/v1")
  @Operation(summary = "Get Data From Prompts")
  public ResponseEntity<String> getResponseFromOpenAiV1(
      @RequestParam(value = "prompt", required = true) String prompt) {
    var aiResponse = chatService.getResponseFromOpenAiV1(prompt);
    return ResponseEntity.ok(aiResponse);
  }

  @GetMapping("/chat/by/prompts/v2")
  @Operation(summary = "Get MetaData For Request & Response")
  public ResponseEntity<String> getResponseFromOpenAiV2(
      @RequestParam(value = "prompt", required = true) String prompt) {
    var aiResponse = chatService.getResponseFromOpenAiV2(prompt);
    return ResponseEntity.ok(aiResponse);
  }

  @GetMapping("/chat/by/prompts/v3")
  @Operation(summary = "Get Data from Advisor")
  public ResponseEntity<List<LangaugeInfoResponse>> getResponseFromOpenAiV3(
      @RequestParam(value = "prompt", required = true) String prompt) {
    List<LangaugeInfoResponse> aiResponse = chatService.getResponseFromOpenAiV3(prompt);
    return ResponseEntity.ok(aiResponse);
  }



}
