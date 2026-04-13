package com.example.ApplicationTracker.controller;

import com.example.ApplicationTracker.model.Job;
import com.example.ApplicationTracker.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/jobs")
@CrossOrigin
public class JobController {

    @Autowired
    private JobService service;

    // ✅ ADD JOB
    @PostMapping
    public Job addJob(@RequestBody Job job) {
        return service.addJob(job);
    }

    // ✅ GET ALL JOBS
    @GetMapping
    public List<Job> getJobs() {
        return service.getAllJobs();
    }

    // ✅ DELETE JOB
    @DeleteMapping("/{id}")
    public void deleteJob(@PathVariable Long id) {
        service.deleteJob(id);
    }

    // ✅ UPDATE JOB
    @PutMapping("/{id}")
    public Job updateJob(@PathVariable Long id, @RequestBody Job job) {
        return service.updateJob(id, job);
    }

}