package com.example.worker_service.service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.worker_service.model.WorkResult;
import com.example.worker_service.model.WorkerRequest;
import com.example.worker_service.model.WorkerResponse;
import com.example.worker_service.repository.WorkResultRepository;

@Service
public class WorkerService {

  private static final Logger LOG = LoggerFactory.getLogger(WorkerService.class);

  @Autowired
  private WorkResultRepository objWorkResultRepository;

  public WorkerResponse process(WorkerRequest request) {
    LOG.info("WorkerService.process() started for file: {}", request.getStrFileName());

    try {
      String strContent = request.getStrContent();

      LOG.debug("Processing content for fileRecordId: {}", request.getiFileRecordId());

      // Do the actual work
      int iCharCount = strContent.length();
      int iWordCount = strContent.trim().isEmpty() ? 0
          : strContent.trim().split("\\s+").length;

      LOG.info("Calculated counts for file {} -> Characters: {}, Words: {}",
          request.getStrFileName(), iCharCount, iWordCount);

      // Save result
      WorkResult result = new WorkResult(
          request.getStrFileName(),
          request.getiFileRecordId(),
          iCharCount,
          iWordCount,
          "PROCESSED");

      objWorkResultRepository.save(result);

      LOG.info("Work result saved successfully for fileRecordId: {}", request.getiFileRecordId());
      WorkerResponse response = new WorkerResponse(
          "SUCCESS",
          "File processed successfully: " + request.getStrFileName(),
          iCharCount,
          iWordCount);

      LOG.info("WorkerService.process() completed successfully for file: {}", request.getStrFileName());
      return response;

    } catch (Exception ex) {
      LOG.error("Error occurred while processing file: {}", request.getStrFileName(), ex);
      return new WorkerResponse(
          "FAILED",
          "Error processing file: " + request.getStrFileName(),
          0,
          0);
    }
  }

  public List<WorkResult> getAllResults() {

    LOG.info("Fetching all processed work results");
    List<WorkResult> results = objWorkResultRepository.findAll();
    LOG.info("Total results fetched: {}", results.size());

    return results;
  }
}