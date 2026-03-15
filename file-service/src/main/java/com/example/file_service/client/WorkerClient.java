package com.example.file_service.client;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.example.file_service.model.WorkerRequest;
import com.example.file_service.model.WorkerResponse;

@Component
public class WorkerClient {

  private static final Logger LOG = LoggerFactory.getLogger(WorkerClient.class);

  @Autowired
  private RestTemplate restTemplate;

  @Value("${worker.service.url}")
  private String strWorkerUrl;

  public WorkerResponse sendToWorker(WorkerRequest objRequest) {
    LOG.info("Calling worker-service for file: {}", objRequest.getStrFileName());
    try {
      WorkerResponse response = restTemplate.postForObject(
          strWorkerUrl,
          objRequest,
          WorkerResponse.class);

      LOG.info("Worker-service responded with status: {}", response.getStrStatus());
      return response;

    } catch (RestClientException e) {
      LOG.error("Worker-service call failed. Worker may be down.", e);
      WorkerResponse fallback = new WorkerResponse();
      fallback.setStrStatus("WORKER_UNAVAILABLE");
      fallback.setStrMessage("Worker service is down. File saved locally.");
      return fallback;
    }
  }
}
