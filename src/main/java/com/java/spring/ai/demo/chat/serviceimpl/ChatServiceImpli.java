package com.java.spring.ai.demo.chat.serviceimpl;

import java.util.List;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import com.java.spring.ai.demo.chat.domain.LangaugeInfoResponse;
import com.java.spring.ai.demo.chat.service.ChatService;

@Service
public class ChatServiceImpli implements ChatService {

  @Autowired
  ChatClient chatClient;

  @Override
  public String getResponseFromOpenAiV1(String prompt) {

    // Default prompting
    // String response = chatClient.prompt(prompt).call().content();

    // Fluent call prompting
    // String promptResponse = chatClient.prompt().user(prompt).system("In Ipl").call().content();

    // By Prompt object
    String userName = "Darshan";
    String topic = "AI integration";
    String question = "Can you explain how it works?";

    // Combine variables into one prompt
    String promptText =
        "Hello " + userName + ", I have a question about " + topic + ": " + question;

    // Create the Prompt object
    Prompt promptRequest = new Prompt(promptText);
    String promptResponse = chatClient.prompt(promptRequest).call().content();

    return promptResponse;
  }

  @Override
  public String getResponseFromOpenAiV2(String prompt) {

    // Get MetaData for Request and response
    // { id: chatcmpl-CrLsQhtbySMmpwHOGMEBKrHPxWnoo, usage: DefaultUsage{promptTokens=12,
    // completionTokens=37, totalTokens=49}, rateLimit: { @type:
    // org.springframework.ai.openai.metadata.OpenAiRateLimit, requestsLimit: 10000,
    // requestsRemaining: 9999, requestsReset: PT1M4S, tokensLimit: 200000; tokensRemaining: 199993;
    // tokensReset: PT0.002S } }

    // String response = chatClient.prompt(prompt).call().chatResponse().getMetadata().toString();

    String response =
        chatClient.prompt(prompt).call().chatResponse().getResult().getOutput().getText();

    return response;
  }

  @Override
  public List<LangaugeInfoResponse> getResponseFromOpenAiV3(String prompt) {
    // TODO Auto-generated method stub

    List<LangaugeInfoResponse> response = chatClient.prompt(prompt).call()
        .entity(new ParameterizedTypeReference<List<LangaugeInfoResponse>>() {});

    return response;
  }

}
