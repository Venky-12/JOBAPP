package com.projects.companyms.controller;

import com.projects.companyms.entities.Company;
import com.projects.companyms.serviceImpl.CompanyServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/companies")
public class CompanyController {

    private final CompanyServiceImpl companyService;

    public CompanyController(CompanyServiceImpl companyService){
        this.companyService = companyService;
    }

    @GetMapping
    public ResponseEntity<?> findAll(){
        return  companyService.getCompanies();
    }

    @PostMapping
    public ResponseEntity<?> createCompany(@RequestBody Company company){
        return companyService.createCompany(company);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCompany(@RequestBody Company company, @PathVariable Long id){
        return companyService.updateCompany(company,id);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCompany(@PathVariable long id){
        return companyService.deleteCompany(id);
    }

    @GetMapping("/company/{id}")
    public ResponseEntity<?> getCompany(@PathVariable long id){
        return companyService.getCompany(id);
    }
}
