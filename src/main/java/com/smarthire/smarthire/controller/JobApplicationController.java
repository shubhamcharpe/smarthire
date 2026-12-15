package com.smarthire.smarthire.controller;

import com.smarthire.smarthire.entity.JobApplication;
import com.smarthire.smarthire.service.JobApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobApplicationController {

    private final JobApplicationService service;

    @PostMapping
    public JobApplication create(@Valid @RequestBody JobApplication job, Authentication auth) {
        return service.create(job, auth.getName());
    }

    @GetMapping
    public List<JobApplication> getAll(Authentication auth) {
        return service.getAll(auth.getName());
    }

    @GetMapping("/{id}")
    public JobApplication getById(@PathVariable Long id, Authentication auth) {
        return service.getById(id, auth.getName());
    }

    @PutMapping("/{id}")
    public JobApplication update(@PathVariable Long id, @RequestBody JobApplication job, Authentication auth) {
        return service.update(id, job, auth.getName());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, Authentication auth) {
        service.delete(id, auth.getName());
    }
}