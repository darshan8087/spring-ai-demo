package com.java.spring.ai.demo.chat.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiModelConfig {

  @Bean
  public ChatClient chatClient(ChatClient.Builder bulilder) {
    return bulilder.build();
  }

}
