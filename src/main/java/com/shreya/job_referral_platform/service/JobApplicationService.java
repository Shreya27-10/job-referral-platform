package com.shreya.job_referral_platform.service;

import com.shreya.job_referral_platform.dto.ApplyRequest;
import com.shreya.job_referral_platform.entity.*;
import com.shreya.job_referral_platform.exception.*;
import com.shreya.job_referral_platform.repository.JobApplicationRepository;
import com.shreya.job_referral_platform.repository.JobRepository;
import com.shreya.job_referral_platform.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobApplicationService {

    private final JobApplicationRepository applicationRepository;
    private final UserRepository userRepository;
    private final JobRepository jobRepository;

    public JobApplicationService(JobApplicationRepository applicationRepository,
                                 UserRepository userRepository,
                                 JobRepository jobRepository) {
        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
    }

    public JobApplication apply(Long jobId, Long seekerId, ApplyRequest request) {
        User seeker = userRepository.findById(seekerId)
                .orElseThrow(() -> new UserNotFoundException("Seeker not found"));

        if (seeker.getRole() != Role.SEEKER) {
            throw new AccessDeniedException("Only seekers can apply for jobs");
        }

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new JobNotFoundException("Job not found"));

        if (applicationRepository.existsBySeekerIdAndJobId(seekerId, jobId)) {
            throw new DuplicateApplicationException("You have already applied for this job");
        }

        JobApplication application = new JobApplication();
        application.setSeeker(seeker);
        application.setJob(job);
        application.setResumeLink(request.getResumeLink());
        application.setMessage(request.getMessage());
        application.setStatus(ApplicationStatus.PENDING);

        return applicationRepository.save(application);
    }

    public List<JobApplication> getApplicationsForJob(Long jobId, Long employeeId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new JobNotFoundException("Job not found"));

        if (!job.getPostedBy().getId().equals(employeeId)) {
            throw new AccessDeniedException("You can view applications only for your own jobs");
        }

        return applicationRepository.findByJobId(jobId);
    }

    public JobApplication updateStatus(Long applicationId, Long employeeId, ApplicationStatus newStatus) {
        JobApplication application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ApplicationNotFoundException("Application not found"));

        if (!application.getJob().getPostedBy().getId().equals(employeeId)) {
            throw new AccessDeniedException("You can update applications only for your own jobs");
        }

        application.setStatus(newStatus);
        return applicationRepository.save(application);
    }

    public List<JobApplication> getApplicationsForSeeker(Long seekerId) {
        User seeker = userRepository.findById(seekerId)
                .orElseThrow(() -> new UserNotFoundException("Seeker not found"));

        if (seeker.getRole() != Role.SEEKER) {
            throw new AccessDeniedException("Only seekers have applications");
        }

        return applicationRepository.findBySeekerId(seekerId);
    }

}
