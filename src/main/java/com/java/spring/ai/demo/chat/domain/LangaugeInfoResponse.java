package com.java.spring.ai.demo.chat.domain;

public class LangaugeInfoResponse {

  public String languageName;
  public String usedInWhichCountry;

  public String getLanguageName() {
    return languageName;
  }

  public String getUsedInWhichCountry() {
    return usedInWhichCountry;
  }

  public void setLanguageName(String languageName) {
    this.languageName = languageName;
  }

  public void setUsedInWhichCountry(String usedInWhichCountry) {
    this.usedInWhichCountry = usedInWhichCountry;
  }


}
