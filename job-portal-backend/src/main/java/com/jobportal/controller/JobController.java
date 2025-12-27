package com.jobportal.controller;

import com.jobportal.model.Job;
import com.jobportal.service.JobService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    // RECRUITER: Post Job
    @PreAuthorize("hasRole('RECRUITER')")
    @PostMapping
    public Job createJob(@RequestBody Job job, Authentication authentication) {
        String recruiterEmail = authentication.getName(); // JWT subject
        return jobService.createJob(job, recruiterEmail);
    }

    // CANDIDATE: View Jobs
    @PreAuthorize("hasAnyRole('RECRUITER','CANDIDATE')")
    @GetMapping
    public List<Job> getJobs() {
        return jobService.getAllJobs();
    }
}

