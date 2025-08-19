package com.projects.jobapp.company.serviceImpl;

import com.projects.jobapp.company.entities.Company;
import com.projects.jobapp.company.repository.CompanyRepository;
import com.projects.jobapp.company.service.CompanyService;
import com.projects.jobapp.job.entities.JobEntity;
import com.projects.jobapp.job.repository.JobRepository;
import com.projects.jobapp.review.entity.Review;
import com.projects.jobapp.review.repository.ReviewRepository;
import org.apache.logging.log4j.util.Strings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;


    private  final JobRepository jobRepository;


    private final ReviewRepository reviewRepository;

    private static final Logger logger = LoggerFactory.getLogger(CompanyServiceImpl.class);

    public CompanyServiceImpl(CompanyRepository companyRepository, JobRepository jobRepository,ReviewRepository reviewRepository){
        this.companyRepository = companyRepository;
        this.jobRepository = jobRepository;
        this.reviewRepository = reviewRepository;
    }




    @Override
    public ResponseEntity<?> getCompanies() {
        if(logger.isDebugEnabled()){
            logger.debug("inside get companies");
        }
        return new ResponseEntity<>(companyRepository.findAll(), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> createCompany(Company company) {
        try {
            // Handle jobs
            if (company.getJobs() != null) {
                List<JobEntity> newJobs = new ArrayList<>();

                for (JobEntity job : company.getJobs()) {
                    JobEntity jobToAdd;
                    if (job.getId() != null) {
                        Optional<JobEntity> jobData = jobRepository.findById(job.getId());
                        jobToAdd = jobData.orElseGet(() -> {
                            job.setId(null);
                            return job;
                        });
                    } else {
                        jobToAdd = job;
                    }

                    jobToAdd.setCompany(company);
                    newJobs.add(jobToAdd);
                }

                company.setJobs(newJobs);
            }

            // Handle reviews
            if (company.getReviews() != null) {
                List<Review> newReviews = new ArrayList<>();

                for (Review review : company.getReviews()) {
                    Review reviewToAdd;
                    if (review.getId() != null) {
                        Optional<Review> reviewData = reviewRepository.findById(review.getId());
                        reviewToAdd = reviewData.orElseGet(() -> {
                            review.setId(null);
                            return review;
                        });
                    } else {
                        reviewToAdd = review;
                    }

                    reviewToAdd.setCompany(company);
                    newReviews.add(reviewToAdd);
                }

                company.setReviews(newReviews);
            }

            companyRepository.save(company);
            return new ResponseEntity<>("Company added successfully", HttpStatus.CREATED);

        } catch (Exception ex) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }



    @Override
    public ResponseEntity<?> addNewJobToComapany(Long companyId, JobEntity job) {
        Optional<Company> company = companyRepository.findById(companyId);
        if(company.isPresent()){
            Company currCompany = company.get();
            List<JobEntity> jobs = currCompany.getJobs();
            job.setCompany(currCompany);
            jobs.add(job);
            companyRepository.save(currCompany);
            return new ResponseEntity<>("Job added successfully",HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @Override
    public ResponseEntity<?> updateCompany(Company company, Long id) {
        Optional<Company> companyOptional = companyRepository.findById(id);
        if(companyOptional.isPresent()){
            Company companyToUpdate = companyOptional.get();
            if(company.getDescription()!=null && !Strings.isEmpty(company.getDescription()))
               companyToUpdate.setDescription(company.getDescription());
            if(company.getName()!=null && !Strings.isEmpty(company.getName()))
                companyToUpdate.setDescription(company.getName());
            if(company.getJobs()!=null && !company.getJobs().isEmpty())
                company.setJobs(company.getJobs());
            companyRepository.save(companyToUpdate);
            return new ResponseEntity<>("Company updated successfully",HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }


    @Override
    public ResponseEntity<?> deleteCompany(Long id) {
        if(companyRepository.existsById(id)) {
            companyRepository.deleteById(id);
            return new ResponseEntity<>("Company deleted successfully", HttpStatus.OK);
        }else{
            return new ResponseEntity<>("Company not found",HttpStatus.BAD_REQUEST);
        }
    }

    @Override
    public ResponseEntity<?> getCompany(long id) {
        Optional<Company> company = companyRepository.findById(id);
        if(company.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(company);
    }


}
