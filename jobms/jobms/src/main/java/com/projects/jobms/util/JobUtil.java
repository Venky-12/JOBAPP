package com.projects.jobms.util;

import com.projects.jobms.entities.JobEntity;
import com.projects.jobms.external.Company;
import com.projects.jobms.model.Job;
import org.springframework.stereotype.Service;

@Service
public class JobUtil {

        public static JobEntity toEntity(Job job) {
            JobEntity entity = new JobEntity();
            entity.setId(job.getId());
            entity.setTitle(job.getTitle());
            entity.setDescription(job.getDescription());
            entity.setMinSalary(job.getMinSalary());
            entity.setMaxSalary(job.getMaxSalary());
            entity.setLocation(job.getLocation());
            entity.setCompanyId(job.getCompany().getId());
            return entity;
        }

        public static Job toModel(JobEntity entity, Company company) {
            Job job = new Job();
            job.setId(entity.getId());
            job.setTitle(entity.getTitle());
            job.setDescription(entity.getDescription());
            job.setMinSalary(entity.getMinSalary());
            job.setMaxSalary(entity.getMaxSalary());
            job.setLocation(entity.getLocation());
            job.setCompany(company);
            return job;
        }


}
