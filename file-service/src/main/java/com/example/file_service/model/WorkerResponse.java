package com.example.file_service.model;

public class WorkerResponse {

  private String strStatus;
  private String strMessage;
  private int iCharCount;
  private int iWordCount;

  public String getStrStatus() {
    return strStatus;
  }

  public void setStrStatus(String strStatus) {
    this.strStatus = strStatus;
  }

  public String getStrMessage() {
    return strMessage;
  }

  public void setStrMessage(String strMessage) {
    this.strMessage = strMessage;
  }

  public int getiCharCount() {
    return iCharCount;
  }

  public void setiCharCount(int iCharCount) {
    this.iCharCount = iCharCount;
  }

  public int getiWordCount() {
    return iWordCount;
  }

  public void setiWordCount(int iWordCount) {
    this.iWordCount = iWordCount;
  }

}
