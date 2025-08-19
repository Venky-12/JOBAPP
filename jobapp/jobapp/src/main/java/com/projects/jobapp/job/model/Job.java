package com.projects.jobapp.job.model;

import com.projects.jobapp.company.entities.Company;

import java.util.Objects;

public class Job {

    private Long id;

    private Company company;

    public String getTitle() {
        return title;
    }

    public Job() {
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Job(Long id, String location, String maxSalary, String minSalary, String description, String title, Company company) {
        this.id = id;
        this.location = location;
        this.maxSalary = maxSalary;
        this.minSalaray = minSalary;
        this.description = description;
        this.title = title;
        this.company = company;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMinSalaray() {
        return minSalaray;
    }

    public void setMinSalaray(String minSalaray) {
        this.minSalaray = minSalaray;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Job job = (Job) o;
        return Objects.equals(id, job.id) && Objects.equals(title, job.title) && Objects.equals(description, job.description) && Objects.equals(minSalaray, job.minSalaray) && Objects.equals(maxSalary, job.maxSalary) && Objects.equals(location, job.location);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, description, minSalaray, maxSalary, location);
    }

    private String title;
    private String description;
    private String minSalaray;
    private String maxSalary;
    private String location;


}
