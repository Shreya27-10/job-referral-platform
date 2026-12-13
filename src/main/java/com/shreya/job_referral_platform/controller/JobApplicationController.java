package com.shreya.job_referral_platform.controller;

import com.shreya.job_referral_platform.dto.ApplicationResponse;
import com.shreya.job_referral_platform.dto.ApplyRequest;
import com.shreya.job_referral_platform.entity.ApplicationStatus;
import com.shreya.job_referral_platform.entity.JobApplication;
import com.shreya.job_referral_platform.service.JobApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {

    private final JobApplicationService applicationService;

    public JobApplicationController(JobApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> apply(@RequestParam Long jobId,
                                                     @AuthenticationPrincipal Long seekerId,
                                                     @Valid @RequestBody ApplyRequest request) {
        JobApplication saved = applicationService.apply(jobId, seekerId, request);
        return ResponseEntity.ok(Map.of(
                "message", "Applied successfully",
                "applicationId", saved.getId(),
                "status", saved.getStatus()));
    }

    @GetMapping("/job/{jobId}")
    public List<ApplicationResponse> getApplicationsForJob(@PathVariable Long jobId,
                                                           @AuthenticationPrincipal Long employeeId) {
        return applicationService.getApplicationsForJob(jobId, employeeId)
                .stream()
                .map(ApplicationResponse::new)
                .toList();
    }

    @PutMapping("/{applicationId}/status")
    public ApplicationResponse updateStatus(@PathVariable Long applicationId,
                                            @AuthenticationPrincipal Long employeeId,
                                            @RequestParam ApplicationStatus status) {
        return new ApplicationResponse(
                applicationService.updateStatus(applicationId, employeeId, status));
    }

    @GetMapping("/my")
    public List<ApplicationResponse> getMyApplications(@AuthenticationPrincipal Long seekerId) {
        return applicationService.getApplicationsForSeeker(seekerId)
                .stream()
                .map(ApplicationResponse::new)
                .toList();
    }

}
