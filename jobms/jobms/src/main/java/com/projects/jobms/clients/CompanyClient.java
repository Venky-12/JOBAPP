package com.projects.jobms.clients;

import com.projects.jobms.external.Company;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "COMPANYMS",url = "${company-service.url}")
public interface CompanyClient {

    @GetMapping("/companies/company/{companyId}")
    Company getCompany(@PathVariable Long companyId);
}
