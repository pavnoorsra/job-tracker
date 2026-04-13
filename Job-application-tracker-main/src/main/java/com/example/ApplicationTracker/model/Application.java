package com.example.ApplicationTracker.model;

import jakarta.persistence.*;

@Entity
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long jobId;
    private String status;

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public Long getJobId() { return jobId; }
    public String getStatus() { return status; }

    public void setUserId(Long userId) { this.userId = userId; }
    public void setJobId(Long jobId) { this.jobId = jobId; }
    public void setStatus(String status) { this.status = status; }
}