package com.example.file_service.service;

import java.io.IOException;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.file_service.client.WorkerClient;
import com.example.file_service.model.FileRecord;
import com.example.file_service.model.WorkerRequest;
import com.example.file_service.model.WorkerResponse;
import com.example.file_service.repository.FileRepository;

@Service
public class FileService {

    private static final Logger LOG = LoggerFactory.getLogger(FileService.class);

    @Autowired
    private FileRepository objFileRepository;

    @Autowired
    private WorkerClient objWorkerClient;

    public WorkerResponse handleUpload(MultipartFile file) throws IOException {
        LOG.info("File upload started. File name: {}", file.getOriginalFilename());

        // Step 1 — validate
        validateFile(file);
        LOG.debug("File validation successful for {}", file.getOriginalFilename());

        // Step 2 — read content
        String strContent = new String(file.getBytes());
        LOG.debug("File content read successfully. Size: {} bytes", file.getSize());

        // Step 3 — save record
        FileRecord objRecord = new FileRecord(
                file.getOriginalFilename(),
                file.getContentType(),
                file.getSize(),
                "UPLOADED");

        objFileRepository.save(objRecord);

        LOG.info("File record saved in DB with ID: {}", objRecord.getId());

        // Step 4 — update status
        objRecord.setStrStatus("SENT_TO_WORKER");
        objFileRepository.save(objRecord);

        LOG.info("File status updated to SENT_TO_WORKER for ID: {}", objRecord.getId());

        // Step 5 — call worker-service
        WorkerRequest objWorkerRequest = new WorkerRequest(
                file.getOriginalFilename(),
                strContent,
                objRecord.getId());

        LOG.info("Sending file to worker-service. File ID: {}", objRecord.getId());
        WorkerResponse response = objWorkerClient.sendToWorker(objWorkerRequest);
        LOG.info("Worker-service response received. Status: {}", response.getStrStatus());

        return response;
    }

    private void validateFile(MultipartFile file) {
        LOG.debug("Validating uploaded file");

        if (file.isEmpty()) {
            LOG.warn("Uploaded file is empty");
            throw new IllegalArgumentException("File must not be empty");
        }
        if (file.getSize() > 5 * 1024 * 1024) {
            LOG.warn("File size exceeded limit: {} bytes", file.getSize());
            throw new IllegalArgumentException("File size must be under 5MB");
        }

        String name = file.getOriginalFilename();

        if (name == null || (!name.endsWith(".txt") && !name.endsWith(".csv"))) {
            LOG.warn("Invalid file type: {}", name);
            throw new IllegalArgumentException("Only .txt and .csv files are allowed");
        }

        LOG.debug("File validation completed successfully");
    }

    public List<FileRecord> getAllRecords() {
        LOG.info("Fetching all uploaded file records");
        List<FileRecord> records = objFileRepository.findAll();
        LOG.info("Total file records fetched: {}", records.size());

        return records;
    }
}
