package com.projects.jobapp.company.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.projects.jobapp.job.entities.JobEntity;
import com.projects.jobapp.review.entity.Review;
import jakarta.persistence.*;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "companies")
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonIgnoreProperties("company")
    private List<JobEntity> jobs;

    @OneToMany(mappedBy = "company",cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonIgnoreProperties("company")
    private List<Review> reviews;

    // Default constructor required by JPA
    public Company() {
    }

    // Parameterized constructor
    public Company(Long id, String name, String description, List<JobEntity> jobs,List<Review> reviews) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.jobs = jobs;
        this.reviews = reviews;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public List<JobEntity> getJobs() {
        return jobs;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setJobs(List<JobEntity> jobs) {
        this.jobs = jobs;
    }
    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews){
        this.reviews = reviews;
    }
}
