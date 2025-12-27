package com.java.spring.ai.demo.chat.service;

import java.util.List;
import com.java.spring.ai.demo.chat.domain.LangaugeInfoResponse;

public interface ChatService {

  String getResponseFromOpenAiV1(String prompt);

  String getResponseFromOpenAiV2(String prompt);

  List<LangaugeInfoResponse> getResponseFromOpenAiV3(String prompt);

}
