package com.projects.jobapp.job.util;

import com.projects.jobapp.job.entities.JobEntity;
import com.projects.jobapp.job.model.Job;
import org.springframework.stereotype.Service;

@Service
public class JobUtil {

        public static JobEntity toEntity(Job job) {
            JobEntity entity = new JobEntity();
            entity.setId(job.getId());
            entity.setTitle(job.getTitle());
            entity.setDescription(job.getDescription());
            entity.setMinSalary(job.getMinSalaray());
            entity.setMaxSalary(job.getMaxSalary());
            entity.setLocation(job.getLocation());
            entity.setCompany(job.getCompany());
            return entity;
        }

        public static Job toModel(JobEntity entity) {
            Job job = new Job();
            job.setId(entity.getId());
            job.setTitle(entity.getTitle());
            job.setDescription(entity.getDescription());
            job.setMinSalaray(entity.getMinSalary());
            job.setMaxSalary(entity.getMaxSalary());
            job.setLocation(entity.getLocation());
            job.setCompany(entity.getCompany());
            return job;
        }


}
