package com.example.worker_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "work_results")
public class WorkResult {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;

  private String strFileName;
  private Integer iFileRecordId;
  private int iCharCount;
  private int iWordCount;
  private String strStatus;

  public WorkResult() {
  }

  public WorkResult(String strFileName, Integer iFileRecordId, int iCharCount, int iWordCount,
      String strStatus) {
    this.strFileName = strFileName;
    this.iFileRecordId = iFileRecordId;
    this.iCharCount = iCharCount;
    this.iWordCount = iWordCount;
    this.strStatus = strStatus;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getStrFileName() {
    return strFileName;
  }

  public void setStrFileName(String strFileName) {
    this.strFileName = strFileName;
  }

  public Integer getiFileRecordId() {
    return iFileRecordId;
  }

  public void setiFileRecordId(Integer iFileRecordId) {
    this.iFileRecordId = iFileRecordId;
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

  public String getStrStatus() {
    return strStatus;
  }

  public void setStrStatus(String strStatus) {
    this.strStatus = strStatus;
  }

}
