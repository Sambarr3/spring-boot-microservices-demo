package com.example.worker_service.model;

public class WorkerRequest {

  private String strFileName;
  private String strContent;
  private Integer iFileRecordId;

  public String getStrFileName() {
    return strFileName;
  }

  public void setStrFileName(String strFileName) {
    this.strFileName = strFileName;
  }

  public String getStrContent() {
    return strContent;
  }

  public void setStrContent(String strContent) {
    this.strContent = strContent;
  }

  public Integer getiFileRecordId() {
    return iFileRecordId;
  }

  public void setiFileRecordId(Integer iFileRecordId) {
    this.iFileRecordId = iFileRecordId;
  }

}
