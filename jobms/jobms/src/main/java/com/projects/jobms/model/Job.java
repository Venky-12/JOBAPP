package com.projects.jobms.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.projects.jobms.external.Company;
import com.projects.jobms.external.Review;

import java.util.Objects;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Job {

    private Long id;
    private String title;
    private String description;
    private String minSalary;
    private String maxSalary;
    private String location;
    private Company company;

    // Constructors
    public Job() {
    }

    public Job(Long id, String location, String maxSalary, String minSalary, String description, String title,Company company) {
        this.id = id;
        this.location = location;
        this.maxSalary = maxSalary;
        this.minSalary = minSalary;
        this.description = description;
        this.title = title;
        this.company=company;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMinSalary() {
        return minSalary;
    }

    public void setMinSalary(String minSalary) {
        this.minSalary = minSalary;
    }

    public String getMaxSalary() {
        return maxSalary;
    }

    public void setMaxSalary(String maxSalary) {
        this.maxSalary = maxSalary;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }



    // equals and hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Job job)) return false;
        return Objects.equals(id, job.id) &&
                Objects.equals(title, job.title) &&
                Objects.equals(description, job.description) &&
                Objects.equals(minSalary, job.minSalary) &&
                Objects.equals(maxSalary, job.maxSalary) &&
                Objects.equals(location, job.location);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, description, minSalary, maxSalary, location);
    }
}
