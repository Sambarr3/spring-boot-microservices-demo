package com.example.file_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.file_service.model.FileRecord;

@Repository
public interface FileRepository extends JpaRepository<FileRecord, Integer> {
  // JpaRepository gives you save(), findById(), findAll(), delete() for free
}
