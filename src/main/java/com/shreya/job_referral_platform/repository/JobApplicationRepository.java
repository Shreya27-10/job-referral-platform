package com.shreya.job_referral_platform.repository;

import com.shreya.job_referral_platform.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {

    List<JobApplication> findByJobId(Long jobId);
    boolean existsBySeekerIdAndJobId(Long seekerId, Long jobId);

}
