package com.shreya.job_referral_platform.service;

import com.shreya.job_referral_platform.dto.UserResponse;
import com.shreya.job_referral_platform.entity.*;
import com.shreya.job_referral_platform.exception.AccessDeniedException;
import com.shreya.job_referral_platform.exception.JobNotFoundException;
import com.shreya.job_referral_platform.exception.UserNotFoundException;
import com.shreya.job_referral_platform.repository.JobRepository;
import com.shreya.job_referral_platform.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    public JobService(JobRepository jobRepository, UserRepository userRepository){
        this.jobRepository=jobRepository;
        this.userRepository=userRepository;
    }

    public Job createJob(Job job, Long employeeId){
        User employee=userRepository.findById(employeeId)
                .orElseThrow(()->new UserNotFoundException("Employee not found"));

        if(employee.getRole()!= Role.EMPLOYEE){
            throw new AccessDeniedException("Only employee can post jobs");
        }

        job.setPostedBy(employee);
        return jobRepository.save(job);
    }

    public List<Job> getJobs(String company, String title) {
        if(company != null && !company.isBlank()) {
            return jobRepository.findByCompanyNameContainingIgnoreCase(company);
        }

        if(title != null && !title.isBlank()) {
            return jobRepository.findByJobTitleContainingIgnoreCase(title);
        }
        return jobRepository.findAll();

    }

    public Job updateJob(Long jobId, Job updatedJob, Long employeeId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(()-> new JobNotFoundException("Job not found"));

        if(!job.getPostedBy().getId().equals(employeeId)) {
            throw new AccessDeniedException("You can edit only your own jobs");

        }

        job.setCompanyName(updatedJob.getCompanyName());
        job.setJobTitle(updatedJob.getJobTitle());
        job.setLocation(updatedJob.getLocation());
        job.setExperienceRequired(updatedJob.getExperienceRequired());
        job.setDescription(updatedJob.getDescription());

        return jobRepository.save(job);
    }

    public void deleteJob(Long jobId, Long employeeId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(()->new JobNotFoundException("Job not found"));

        if(!job.getPostedBy().getId().equals(employeeId)) {
            throw new AccessDeniedException("You can delete only your own jobs");

        }
        jobRepository.delete(job);

    }



}
