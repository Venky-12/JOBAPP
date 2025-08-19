package com.projects.jobapp.job.repository;

import com.projects.jobapp.job.entities.JobEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<JobEntity,Long> {
}
