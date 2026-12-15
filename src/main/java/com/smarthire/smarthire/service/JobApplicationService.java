package com.smarthire.smarthire.service;

import com.smarthire.smarthire.entity.JobApplication;
import com.smarthire.smarthire.entity.User;
import com.smarthire.smarthire.repository.JobApplicationRepository;
import com.smarthire.smarthire.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobApplicationService {

    private final JobApplicationRepository repository;
    private final UserRepository userRepository;

    private User getUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public JobApplication create(JobApplication job, String email) {
        job.setId(null);
        job.setUser(getUser(email));
        return repository.save(job);
    }

    public List<JobApplication> getAll(String email) {
        return repository.findByUser(getUser(email));
    }

    public JobApplication getById(Long id, String email) {
        return repository.findByIdAndUser(id, getUser(email))
                .orElseThrow(() -> new RuntimeException("Job not found with id " + id));
    }

    public JobApplication update(Long id, JobApplication updated, String email) {
        JobApplication job = getById(id, email);
        job.setCompanyName(updated.getCompanyName());
        job.setJobTitle(updated.getJobTitle());
        job.setStatus(updated.getStatus());
        job.setNotes(updated.getNotes());
        return repository.save(job);
    }

    public void delete(Long id, String email) {
        JobApplication job = getById(id, email);
        repository.delete(job);
    }
}