package com.projects.companyms.service;


import com.projects.companyms.dto.ReviewMessage;
import com.projects.companyms.entities.Company;
import org.springframework.http.ResponseEntity;

public interface CompanyService {

    ResponseEntity<?>  getCompanies();

    ResponseEntity<?>  createCompany(Company company);

    ResponseEntity<?>  updateCompany(Company company, Long id);

    ResponseEntity<?> deleteCompany(Long id);

    ResponseEntity<?> getCompany(long id);

    public void updateCompanyRating(ReviewMessage reviewMessage);


}
