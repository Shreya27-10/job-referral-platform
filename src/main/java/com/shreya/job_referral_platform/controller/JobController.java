package com.shreya.job_referral_platform.controller;

import com.shreya.job_referral_platform.entity.Job;
import com.shreya.job_referral_platform.service.JobService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService=jobService;
    }

    @PostMapping
    public Job createjob(@Valid @RequestBody Job job, @RequestParam Long employeeId) {
        return jobService.createJob(job, employeeId);
    }

}
