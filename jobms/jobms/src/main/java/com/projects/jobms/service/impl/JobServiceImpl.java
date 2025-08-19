package com.projects.jobms.service.impl;

import com.projects.jobms.clients.CompanyClient;
import com.projects.jobms.clients.ReviewClient;
import com.projects.jobms.entities.JobEntity;
import com.projects.jobms.external.Company;
import com.projects.jobms.external.Review;
import com.projects.jobms.model.Job;
import com.projects.jobms.repository.JobRepository;
import com.projects.jobms.service.JobService;
import com.projects.jobms.util.JobUtil;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class JobServiceImpl implements JobService {

    JobRepository jobRepository;

    @Autowired
    RestTemplate restTemplate;

    int attempts=0;

    @Autowired
    private CompanyClient companyClient;

    @Autowired
    private ReviewClient reviewClient;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
//    @CircuitBreaker(name = "companyBreaker", fallbackMethod = "companyBreakerFailureFallBack")
//    @Retry(name = "companyBreaker", fallbackMethod = "companyBreakerFailureFallBack")
    @RateLimiter(name = "companyBreaker", fallbackMethod = "companyBreakerFailureFallBack")
    public ResponseEntity<?> findAll() {
        System.out.println("Attempt : "+ (++attempts));
        List<JobEntity> jobs = jobRepository.findAll();
        if (jobs.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }

        List<Job> jobWithCompanyDTOS = new ArrayList<>();
        for (JobEntity job : jobs) {
            Company company = companyClient.getCompany(job.getCompanyId());

            if (company != null) {
                List<Review> reviews = reviewClient.getReviews(job.getCompanyId());
                if (reviews != null && !reviews.isEmpty()) {
                    company.setReviews(reviews);
                }
            }
            jobWithCompanyDTOS.add(JobUtil.toModel(job, company));
        }
        return ResponseEntity.ok(jobWithCompanyDTOS);
    }

    public ResponseEntity<?> companyBreakerFailureFallBack(Exception ex) {
        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(List.of("Dummy fallback due to: " + ex.getMessage()));
    }


    @Override
    @Transactional
    public void createJob(JobEntity job) {

        jobRepository.save(job);
    }


    @Override
    public ResponseEntity<?> findById(Long id) {
        List<JobEntity> jobs = jobRepository.findAll();
        Optional<JobEntity> jobRes = jobs.stream()
                .filter(job -> job.getId().equals(id))
                .findFirst();

        if (jobRes.isPresent()) {
            JobEntity job = jobRes.get();

            // Call to company microservice
//            Company company = restTemplate.getForObject(
//                    "http://COMPANYMS:8081/companies/company/" + job.getCompanyId(),
//                    Company.class
//            );

            Company company = companyClient.getCompany(job.getCompanyId());

            // Call to review microservice and set the reviews
            if(company!=null) {
//                ResponseEntity<List<Review>> reviewResponse = restTemplate.exchange(
//                        "http://REVIEWMS:8083/reviews?companyId=" + company.getId(),
//                        HttpMethod.GET,
//                        null,
//                        new ParameterizedTypeReference<List<Review>>() {
//                        }
//                );

                List<Review> reviews = reviewClient.getReviews(company.getId());
                if (reviews != null && !reviews.isEmpty()) {
                    company.setReviews(reviews);
                }
            }




            // You might want to include reviews in the response model too
            return new ResponseEntity<>(JobUtil.toModel(job, company), HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @Override
    public ResponseEntity<?> deleteJobById(Long id) {

        jobRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> updateJobById(Long id, JobEntity job) {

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
            if (null != job.getMinSalary() && !job.getMinSalary().isEmpty() && !job.getMinSalary().isBlank()) {
                currJob.setMinSalary(job.getMinSalary());
            }

            if (null != job.getCompanyId()) {
                currJob.setCompanyId(job.getCompanyId());
            }

            jobRepository.save(currJob);

            return new ResponseEntity<>("Updated Successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
