package com.jobportal.service;

import com.jobportal.exception.BadRequestException;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.model.JobApplication;
import com.jobportal.repository.JobApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobApplicationService {

    private final JobApplicationRepository repository;

    public JobApplicationService(JobApplicationRepository repository) {
        this.repository = repository;
    }

    public JobApplication apply(Long jobId, String candidateEmail) {

        repository.findByJobIdAndCandidateEmail(jobId, candidateEmail)
                .ifPresent(a -> {
                    throw new BadRequestException("Already applied to this job");
                });

        JobApplication application = new JobApplication();
        application.setJobId(jobId);
        application.setCandidateEmail(candidateEmail);
        application.setStatus("APPLIED");

        return repository.save(application);
    }

    public List<JobApplication> getApplicants(Long jobId) {
        return repository.findByJobId(jobId);
    }

    public JobApplication updateStatus(Long applicationId, String status) {

        JobApplication application = repository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));

        application.setStatus(status);
        return repository.save(application);
    }

}
