package com.example.worker_service.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.worker_service.model.WorkResult;
import com.example.worker_service.model.WorkerRequest;
import com.example.worker_service.model.WorkerResponse;
import com.example.worker_service.service.WorkerService;

@RestController
@RequestMapping("/worker")
public class WorkerController {

  private static final Logger LOG = LoggerFactory.getLogger(WorkerController.class);

  @Autowired
  private WorkerService workerService;

  // POST http://localhost:3002/worker/process
  @PostMapping("/process")
  public ResponseEntity<WorkerResponse> process(@RequestBody WorkerRequest request) {
    LOG.info("Received request to process file: {}", request.getStrFileName());
    WorkerResponse response = workerService.process(request);
    LOG.info("Returning response for file: {} with status: {}",
        request.getStrFileName(), response.getStrStatus());

    return ResponseEntity.ok(response);
  }

  // GET http://localhost:3002/worker/results
  @GetMapping("/results")
  public ResponseEntity<List<WorkResult>> getAllResults() {
    LOG.info("Request received to fetch all worker results");
    List<WorkResult> results = workerService.getAllResults();
    LOG.info("Returning {} results", results.size());

    return ResponseEntity.ok(results);
  }
}
