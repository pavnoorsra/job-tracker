package com.example.ApplicationTracker.controller;

import com.example.ApplicationTracker.model.Application;
import com.example.ApplicationTracker.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class ApplicationController {

    @Autowired
    private ApplicationRepository repo;

    // APPLY JOB
    @PostMapping("/apply")
    public Application apply(@RequestBody Application app) {
        app.setStatus("Applied");
        return repo.save(app);
    }

    // EMPLOYER: SEE APPLICANTS OF A JOB
    @GetMapping("/applications/job/{jobId}")
    public List<Application> getByJob(@PathVariable Long jobId) {
        return repo.findByJobId(jobId);
    }

    // USER: SEE HIS APPLICATIONS
    @GetMapping("/applications/user/{userId}")
    public List<Application> getByUser(@PathVariable Long userId) {
        return repo.findByUserId(userId);
    }
}