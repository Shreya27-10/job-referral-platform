package com.shreya.job_referral_platform.dto;

import com.shreya.job_referral_platform.entity.ApplicationStatus;
import com.shreya.job_referral_platform.entity.JobApplication;

import java.time.LocalDateTime;

public class ApplicationResponse {

    private Long id;
    private Long jobId;
    private String jobTitle;
    private String companyName;
    private Long seekerId;
    private String seekerName;
    private String resumeLink;
    private String message;
    private ApplicationStatus status;
    private LocalDateTime createdDate;

    public ApplicationResponse(JobApplication application) {
        this.id = application.getId();
        this.jobId = application.getJob().getId();
        this.jobTitle = application.getJob().getJobTitle();
        this.companyName = application.getJob().getCompanyName();
        this.seekerId = application.getSeeker().getId();
        this.seekerName = application.getSeeker().getName();
        this.resumeLink = application.getResumeLink();
        this.message = application.getMessage();
        this.status = application.getStatus();
        this.createdDate = application.getCreatedDate();
    }

    public Long getId() {
        return id;
    }

    public Long getJobId() {
        return jobId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getCompanyName() {
        return companyName;
    }

    public Long getSeekerId() {
        return seekerId;
    }

    public String getSeekerName() {
        return seekerName;
    }

    public String getResumeLink() {
        return resumeLink;
    }

    public String getMessage() {
        return message;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
}

