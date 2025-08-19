package com.projects.jobapp.company.service;

import com.projects.jobapp.company.entities.Company;
import com.projects.jobapp.job.entities.JobEntity;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface CompanyService {

    ResponseEntity<?>  getCompanies();

    ResponseEntity<?>  createCompany(Company company);

    ResponseEntity<?>  addNewJobToComapany(Long companyId, JobEntity job);

    ResponseEntity<?>  updateCompany(Company company, Long id);

    ResponseEntity<?> deleteCompany(Long id);

    ResponseEntity<?> getCompany(long id);


}
