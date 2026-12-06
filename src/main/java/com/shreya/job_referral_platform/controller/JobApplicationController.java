package com.shreya.job_referral_platform.controller;

import com.shreya.job_referral_platform.dto.ApplyRequest;
import com.shreya.job_referral_platform.entity.JobApplication;
import com.shreya.job_referral_platform.service.JobApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {

    private final JobApplicationService applicationService;

    public JobApplicationController(JobApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> apply(@RequestParam Long jobId,
                                                     @RequestParam Long seekerId,
                                                     @Valid @RequestBody ApplyRequest request) {
        JobApplication saved = applicationService.apply(jobId, seekerId, request);
        return ResponseEntity.ok(Map.of(
                "message", "Applied successfully",
                "applicationId", saved.getId(),
                "status", saved.getStatus()));
    }
}
