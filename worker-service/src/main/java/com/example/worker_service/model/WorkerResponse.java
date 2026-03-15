package com.example.worker_service.model;

public class WorkerResponse {

  private String strStatus;
  private String strMessage;
  private int iCharCount;
  private int iWordCount;

  public WorkerResponse() {
  }

  public WorkerResponse(String strStatus, String strMessage, int iCharCount, int iWordCount) {
    this.strStatus = strStatus;
    this.strMessage = strMessage;
    this.iCharCount = iCharCount;
    this.iWordCount = iWordCount;
  }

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
