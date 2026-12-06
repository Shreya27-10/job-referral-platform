package com.shreya.job_referral_platform.repository;

import com.shreya.job_referral_platform.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    boolean existsBySeekerIdAndJobId(Long seekerId, Long jobId);

}
