package com.jobportal.repository;

import com.jobportal.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface JobApplicationRepository extends JpaRepository<JobApplication,Long> {

    Optional<JobApplication> findByJobIdAndCandidateEmail(Long jobId, String candidateEmail);

    List<JobApplication> findByCandidateEmail(String candidateEmail);

    List<JobApplication> findByJobId(Long jobId);
}
