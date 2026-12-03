package com.shreya.job_referral_platform.repository;

import com.shreya.job_referral_platform.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByPostedById(Long employeeId);

    List<Job> findByCompanyNameContainingIgnoreCase(String companyName);

    List<Job> findByJobTitleContainingIgnoreCase(String jobTitle);


}
