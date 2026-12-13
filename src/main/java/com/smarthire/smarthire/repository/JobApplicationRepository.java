package com.smarthire.smarthire.repository;

import com.smarthire.smarthire.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
}