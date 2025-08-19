package com.projects.jobms.service;

import com.projects.jobms.entities.JobEntity;
import com.projects.jobms.model.Job;
import org.springframework.http.ResponseEntity;


public interface JobService {
    ResponseEntity<?> findAll();

    void createJob(JobEntity job);

    ResponseEntity<?> findById(Long id);

    ResponseEntity<?> deleteJobById(Long id);

    ResponseEntity<?> updateJobById(Long id, JobEntity job);
}
