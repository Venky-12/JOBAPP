package com.projects.jobapp.company.repository;

import com.projects.jobapp.company.entities.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company,Long> {
}
