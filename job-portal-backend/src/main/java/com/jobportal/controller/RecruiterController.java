package com.jobportal.controller;

import com.jobportal.model.JobApplication;
import com.jobportal.service.JobApplicationService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recruiter")
public class RecruiterController {

    private final JobApplicationService service;

    public RecruiterController(JobApplicationService service) {
        this.service = service;
    }

    // VIEW applicants for a job
    @PreAuthorize("hasRole('RECRUITER')")
    @GetMapping("/jobs/{jobId}/applications")
    public List<JobApplication> getApplicants(@PathVariable Long jobId) {
        return service.getApplicants(jobId);
    }

    // UPDATE application status
    @PreAuthorize("hasRole('RECRUITER')")
    @PutMapping("/applications/{applicationId}/status")
    public JobApplication updateStatus(@PathVariable Long applicationId,
                                       @RequestParam String status) {
        return service.updateStatus(applicationId, status);
    }
}
