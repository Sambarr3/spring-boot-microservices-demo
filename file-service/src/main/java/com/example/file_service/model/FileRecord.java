package com.example.file_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "file_records")
public class FileRecord {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;

  private String strFileName;
  private String strFileType;
  private long lFileSize;
  private String strStatus; // "UPLOADED", "VALIDATED", "SENT_TO_WORKER"

  public FileRecord(String fileName, String fileType, Long fileSize, String status) {
    this.strFileName = fileName;
    this.strFileType = fileType;
    this.lFileSize = fileSize;
    this.strStatus = status;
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

  public String getStrFileType() {
    return strFileType;
  }

  public void setStrFileType(String strFileType) {
    this.strFileType = strFileType;
  }

  public long getlFileSize() {
    return lFileSize;
  }

  public void setlFileSize(long lFileSize) {
    this.lFileSize = lFileSize;
  }

  public String getStrStatus() {
    return strStatus;
  }

  public void setStrStatus(String strStatus) {
    this.strStatus = strStatus;
  }

}
