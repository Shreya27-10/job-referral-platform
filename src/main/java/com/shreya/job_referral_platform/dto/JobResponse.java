package com.shreya.job_referral_platform.dto;

import com.shreya.job_referral_platform.entity.Job;

import java.time.LocalDateTime;

public class JobResponse {

    private Long id;
    private String companyName;
    private String jobTitle;
    private String location;
    private String experienceRequired;
    private String description;
    private Long postedById;
    private String postedByName;
    private LocalDateTime createdDate;

    public JobResponse(Job job) {
        this.id = job.getId();
        this.companyName = job.getCompanyName();
        this.jobTitle = job.getJobTitle();
        this.location = job.getLocation();
        this.experienceRequired = job.getExperienceRequired();
        this.description = job.getDescription();
        this.postedById = job.getPostedBy().getId();
        this.postedByName = job.getPostedBy().getName();
        this.createdDate = job.getCreatedDate();
    }

    public Long getId() {
        return id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getLocation() {
        return location;
    }

    public String getExperienceRequired() {
        return experienceRequired;
    }

    public String getDescription() {
        return description;
    }

    public Long getPostedById() {
        return postedById;
    }

    public String getPostedByName() {
        return postedByName;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
}
