package com.example.ApplicationTracker.service;

import com.example.ApplicationTracker.model.Job;
import com.example.ApplicationTracker.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository repo;

    // ADD
    public Job addJob(Job job) {
        return repo.save(job);
    }

    // GET
    public List<Job> getAllJobs() {
        return repo.findAll();
    }

    // DELETE
    public void deleteJob(Long id) {
        repo.deleteById(id);
    }

    // UPDATE
    public Job updateJob(Long id, Job job) {
        Job existing = repo.findById(id).orElse(null);

        if (existing != null) {
            existing.setCompany(job.getCompany());
            existing.setRole(job.getRole());
            existing.setStatus(job.getStatus());
            existing.setDate(job.getDate());
            return repo.save(existing);
        }

        return null;
    }
}