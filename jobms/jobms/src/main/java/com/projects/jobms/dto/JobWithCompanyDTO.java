package com.projects.jobms.dto;

import com.projects.jobms.entities.JobEntity;
import com.projects.jobms.external.Company;

public class JobWithCompanyDTO {
    private JobEntity job;
    private Company company;

    public JobEntity getJob() {
        return job;
    }

    public void setJob(JobEntity job) {
        this.job = job;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }
}
