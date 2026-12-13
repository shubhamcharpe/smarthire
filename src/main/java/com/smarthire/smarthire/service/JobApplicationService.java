package com.smarthire.smarthire.service;

import com.smarthire.smarthire.entity.JobApplication;
import com.smarthire.smarthire.repository.JobApplicationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {

    private final JobApplicationRepository repository;

    public JobApplication create(JobApplication job) {
        return repository.save(job);
    }

    public List<JobApplication> getAll() {
        return repository.findAll();
    }

    public JobApplication getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with id " + id));
    }

    public JobApplication update(Long id, JobApplication updated) {
        JobApplication job = getById(id);
        job.setCompanyName(updated.getCompanyName());
        job.setJobTitle(updated.getJobTitle());
        job.setStatus(updated.getStatus());
        job.setNotes(updated.getNotes());
        return repository.save(job);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}