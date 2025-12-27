package com.jobportal.controller;

import com.jobportal.model.JobApplication;
import com.jobportal.service.JobApplicationService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {

    private final JobApplicationService service;

    public JobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    // CANDIDATE: Apply Job
    @PreAuthorize("hasRole('CANDIDATE')")
    @PostMapping("/{jobId}")
    public JobApplication applyJob(@PathVariable Long jobId,
                                   Authentication authentication) {

        String candidateEmail = authentication.getName(); // JWT subject
        return service.apply(jobId, candidateEmail);
    }
}
