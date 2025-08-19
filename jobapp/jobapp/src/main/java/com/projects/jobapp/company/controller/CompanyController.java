package com.projects.jobapp.company.controller;

import com.projects.jobapp.company.entities.Company;
import com.projects.jobapp.company.service.CompanyService;
import com.projects.jobapp.company.serviceImpl.CompanyServiceImpl;
import com.projects.jobapp.job.entities.JobEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @PostMapping("/job/{companyId}")
    public ResponseEntity<?> addJobToCompany(@PathVariable Long companyId, @RequestBody JobEntity job){
        return companyService.addNewJobToComapany(companyId,job);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCompany(@RequestBody Company company,@PathVariable Long id){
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
