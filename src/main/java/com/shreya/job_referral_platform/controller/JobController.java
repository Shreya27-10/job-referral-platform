package com.shreya.job_referral_platform.controller;

import com.shreya.job_referral_platform.dto.JobResponse;
import com.shreya.job_referral_platform.entity.Job;
import com.shreya.job_referral_platform.service.JobService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService=jobService;
    }

    @PostMapping
    public JobResponse createJob(@Valid @RequestBody Job job, @AuthenticationPrincipal Long employeeId) {
        return new JobResponse(jobService.createJob(job, employeeId));
    }

    @GetMapping
    public List<JobResponse> getJobs(@RequestParam(required=false)String company,
                                     @RequestParam(required = false) String title) {
        return jobService.getJobs(company, title)
                .stream()
                .map(JobResponse::new)
                .toList();

    }

    @PutMapping("/{id}")
    public JobResponse updateJob(@PathVariable Long id,
                                 @Valid @RequestBody Job job,
                                 @AuthenticationPrincipal Long employeeId) {
        return new JobResponse(jobService.updateJob(id, job, employeeId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteJob(@PathVariable Long id,
                                                         @AuthenticationPrincipal Long employeeId) {
        jobService.deleteJob(id, employeeId);
        return ResponseEntity.ok(Map.of("message", "Job deleted successfully"));

    }
}
