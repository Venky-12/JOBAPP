package com.projects.jobms.repository;

import com.projects.jobms.entities.JobEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<JobEntity,Long> {
}
