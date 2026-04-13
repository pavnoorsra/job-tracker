package com.example.ApplicationTracker.controller;

import com.example.ApplicationTracker.model.Application;
import com.example.ApplicationTracker.model.SavedJob;
import com.example.ApplicationTracker.repository.ApplicationRepository;
import com.example.ApplicationTracker.repository.SavedJobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class ApplicationController {

    @Autowired
    private ApplicationRepository appRepo;

    @Autowired
    private SavedJobRepository savedRepo;

    // ✅ APPLY JOB (NO DUPLICATES)
    @PostMapping("/apply")
    public Application apply(@RequestBody Application app) {

        List<Application> existing = appRepo.findByUserId(app.getUserId());

        for (Application a : existing) {
            if (a.getJobId().equals(app.getJobId())) {
                return a; // already applied
            }
        }

        app.setStatus("Applied");
        return appRepo.save(app);
    }

    // ✅ GET USER APPLICATIONS
    @GetMapping("/applications/{userId}")
    public List<Application> getApps(@PathVariable Long userId) {
        return appRepo.findByUserId(userId);
    }

    // ✅ SAVE JOB
    @PostMapping("/save")
    public SavedJob save(@RequestBody SavedJob s) {
        return savedRepo.save(s);
    }

    // ✅ GET SAVED JOBS
    @GetMapping("/saved/{userId}")
    public List<SavedJob> getSaved(@PathVariable Long userId) {
        return savedRepo.findByUserId(userId);
    }

    // ✅ GET APPLICANTS (EMPLOYER)
    @GetMapping("/applicants/{jobId}")
    public List<Application> getApplicants(@PathVariable Long jobId) {
        return appRepo.findByJobId(jobId);
    }
}