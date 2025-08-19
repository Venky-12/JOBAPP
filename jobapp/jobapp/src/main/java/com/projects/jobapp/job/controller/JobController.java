package com.projects.jobapp.job.controller;

import com.projects.jobapp.job.model.Job;
import com.projects.jobapp.job.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
public class JobController {

    @Autowired
    JobService jobService;

    @GetMapping("/jobs")
    public ResponseEntity<?> findAll(){
        return jobService.findAll();
    }

    @PostMapping("/jobs")
    public ResponseEntity<String> createJob(@RequestBody Job job){
        jobService.createJob(job);
        return new ResponseEntity<>("Job added successfully",HttpStatus.CREATED);
    }


    @GetMapping("/job/{id}")
    public ResponseEntity<?> getJobById(@PathVariable("id") Long id){
        return jobService.findById(id);

    }

    @DeleteMapping("/job/delete/{id}")
    public ResponseEntity<?> deleteJobById(@PathVariable("id") Long id){
       return jobService.deleteJobById(id);
    }

    @PutMapping("/update/job/{id}")
    public ResponseEntity<?> updateJobById(@PathVariable Long id,@RequestBody Job job){
       return jobService.updateJobById(id,job);
    }


}
