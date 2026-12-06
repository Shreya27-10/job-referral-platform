package com.shreya.job_referral_platform.dto;

import jakarta.validation.constraints.NotBlank;

public class ApplyRequest {

    @NotBlank(message = "Resume link is required")
    private String resumeLink;

    private String message;

    public String getResumeLink() {
        return resumeLink;
    }

    public void setResumeLink(String resumeLink) {
        this.resumeLink = resumeLink;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }


}
