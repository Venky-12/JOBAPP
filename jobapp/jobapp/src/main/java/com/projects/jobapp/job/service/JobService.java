package com.projects.jobapp.job.service;

import com.projects.jobapp.job.model.Job;
import org.springframework.http.ResponseEntity;

import java.util.Optional;
import java.util.Set;


public interface JobService {
    ResponseEntity<?> findAll();

    void createJob(Job job);

    ResponseEntity<?> findById(Long id);

    ResponseEntity<?> deleteJobById(Long id);

    ResponseEntity<?> updateJobById(Long id, Job job);
}
