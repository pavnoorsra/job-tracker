package com.example.ApplicationTracker.repository;

import com.example.ApplicationTracker.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
}