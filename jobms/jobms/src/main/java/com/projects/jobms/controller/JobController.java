package com.projects.jobms.controller;

import com.projects.jobms.entities.JobEntity;
import com.projects.jobms.model.Job;
import com.projects.jobms.service.JobService;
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
    public ResponseEntity<String> createJob(@RequestBody JobEntity job){
        jobService.createJob(job);
        return new ResponseEntity<>("Job added successfully",HttpStatus.CREATED);
    }


    @GetMapping("/jobs/{id}")
    public ResponseEntity<?> getJobById(@PathVariable("id") Long id){
        return jobService.findById(id);

    }

    @DeleteMapping("/jobs/delete/{id}")
    public ResponseEntity<?> deleteJobById(@PathVariable("id") Long id){
       return jobService.deleteJobById(id);
    }

    @PutMapping("/jobs/update/job/{id}")
    public ResponseEntity<?> updateJobById(@PathVariable Long id,@RequestBody JobEntity job){
       return jobService.updateJobById(id,job);
    }


}
