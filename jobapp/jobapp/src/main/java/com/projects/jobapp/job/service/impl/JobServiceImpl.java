package com.projects.jobapp.job.service.impl;

import com.projects.jobapp.company.entities.Company;
import com.projects.jobapp.company.repository.CompanyRepository;
import com.projects.jobapp.job.entities.JobEntity;
import com.projects.jobapp.job.model.Job;
import com.projects.jobapp.job.repository.JobRepository;
import com.projects.jobapp.job.service.JobService;
import com.projects.jobapp.job.util.JobUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;


@Service
public class JobServiceImpl implements JobService {

    JobRepository jobRepository;

    CompanyRepository companyRepository;

    public JobServiceImpl(JobRepository jobRepository,CompanyRepository companyRepository) {
        this.jobRepository = jobRepository;
        this.companyRepository = companyRepository;
    }

    @Override
    public ResponseEntity<?> findAll() {
        List<JobEntity> jobs = jobRepository.findAll();
        if (jobs.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(jobs);
    }

    @Override
    @Transactional
    public void createJob(Job job) {
        JobEntity jobRes = JobUtil.toEntity(job);

        Company company = job.getCompany();

        if (company != null) {
            // If company has an ID, try to fetch it
            if (company.getId() != null) {
                Optional<Company> existingCompany = companyRepository.findById(company.getId());
                if (existingCompany.isPresent()) {
                    jobRes.setCompany(existingCompany.get()); // use the managed entity
                } else {
                    company.setId(null); // clear invalid ID
                    jobRes.setCompany(companyRepository.saveAndFlush(company)); // persist new company
                }
            } else {
                // No ID means it's a new company — save it
                jobRes.setCompany(companyRepository.saveAndFlush(company));
            }
        }

        jobRepository.save(jobRes);
    }


    @Override
    public ResponseEntity<?> findById(Long id) {
        List<JobEntity> jobs = jobRepository.findAll();
        Optional<JobEntity> jobRes = jobs.stream().filter(job -> job.getId().equals(id)).findFirst();
        if (jobRes.isPresent()) {
            return ResponseEntity.ok(JobUtil.toModel(jobRes.get()));
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @Override
    public ResponseEntity<?> deleteJobById(Long id) {

        jobRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> updateJobById(Long id, Job job) {

        if (job.getId() != null && !id.equals(job.getId())) {
            return new ResponseEntity<>("invalid id : id is not same as mentioned in path", HttpStatus.BAD_REQUEST);
        }

        Optional<JobEntity> jobEntity = jobRepository.findById(id);
        if (jobEntity.isPresent()) {
            JobEntity currJob = jobEntity.get();

            if (null != job.getDescription() && !job.getDescription().isEmpty() && !job.getDescription().isBlank()) {
                currJob.setDescription(job.getDescription());
            }
            if (null != job.getLocation() && !job.getLocation().isEmpty() && !job.getLocation().isBlank()) {
                currJob.setLocation(job.getLocation());
            }
            if (null != job.getTitle() && !job.getTitle().isEmpty() && !job.getTitle().isBlank()) {
                currJob.setTitle(job.getTitle());
            }
            if (null != job.getMaxSalary() && !job.getMaxSalary().isEmpty() && !job.getMaxSalary().isBlank()) {
                currJob.setMaxSalary(job.getMaxSalary());
            }
            if (null != job.getMinSalaray() && !job.getMinSalaray().isEmpty() && !job.getMinSalaray().isBlank()) {
                currJob.setMinSalary(job.getMinSalaray());
            }

            jobRepository.save(currJob);

            return new ResponseEntity<>("Updated Successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
