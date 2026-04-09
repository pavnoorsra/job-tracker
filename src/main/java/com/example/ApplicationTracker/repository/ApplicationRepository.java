package com.example.ApplicationTracker.repository;

import com.example.ApplicationTracker.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application> findByJobId(Long jobId);
    List<Application> findByUserId(Long userId);
}