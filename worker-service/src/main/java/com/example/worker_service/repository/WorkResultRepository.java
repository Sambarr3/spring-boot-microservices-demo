package com.example.worker_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.worker_service.model.WorkResult;

@Repository
public interface WorkResultRepository extends JpaRepository<WorkResult, Integer> {

}
