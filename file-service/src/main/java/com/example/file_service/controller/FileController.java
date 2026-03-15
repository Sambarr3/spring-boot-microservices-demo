package com.example.file_service.controller;

import java.io.IOException;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.file_service.model.FileRecord;
import com.example.file_service.model.WorkerResponse;
import com.example.file_service.service.FileService;

@RestController
@RequestMapping("/file")
public class FileController {

  private static final Logger LOG = LoggerFactory.getLogger(FileController.class);

  @Autowired
  private FileService objFileService;

  // POST http://localhost:3001/file/upload
  @PostMapping("/upload")
  public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file) {
    LOG.info("Upload request received for file: {}", file.getOriginalFilename());
    try {
      WorkerResponse objResponse = objFileService.handleUpload(file);
      LOG.info("Upload completed successfully for file: {}", file.getOriginalFilename());
      return ResponseEntity.ok(objResponse);

    } catch (IllegalArgumentException e) {
      LOG.warn("File validation failed: {}", e.getMessage());
      return ResponseEntity.badRequest().body(e.getMessage());
    } catch (IOException e) {
      LOG.error("File read error for file: {}", file.getOriginalFilename(), e);
      return ResponseEntity.internalServerError().body("Failed to read file");
    }
  }

  // GET http://localhost:3001/file/all
  @GetMapping("/all")
  public ResponseEntity<List<FileRecord>> getAllFiles() {
    LOG.info("Request received to fetch all file records");
    List<FileRecord> records = objFileService.getAllRecords();
    LOG.info("Returning {} file records", records.size());
    return ResponseEntity.ok(records);
  }
}
