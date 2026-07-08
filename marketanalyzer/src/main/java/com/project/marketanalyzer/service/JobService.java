package com.project.marketanalyzer.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.project.marketanalyzer.entity.Job;
import com.project.marketanalyzer.repository.JobRepo;

import jakarta.transaction.Transactional;

@Service
public class JobService {
    private final JobRepo jobRepo;
    private static final Set<String> validTypes = Set.of("Full Time", "Internship", "Contract", "Part Time", "Remote");

    public JobService(JobRepo jobRepo) {
        this.jobRepo = jobRepo;
    }

    // Service Methods
    @Transactional
    public String setJob(Job job) {
        String title = job.getTitle();
        validateTitle(title);
        job.setTitle(title.trim());

        String location = job.getLocation();
        validateLocation(location);
        job.setLocation(location.trim());

        BigDecimal salary = job.getSalary();
        if(validateSalary(salary)) {
            job.setSalary(salary);
        }

        int experience = job.getExperience();
        if(validateExperience(experience)) {
            job.setExperience(experience);
        }

        String type = job.getType();
        validateType(type);
        job.setType(type.trim());

        job.setPostedDate(LocalDate.now());

        jobRepo.save(job);
        
        return "Job saved successfully!";
    }

    @Transactional
    public String getJobByTitle(String title) {
        validateTitle(title);
        Job job = jobRepo.findByTitle(title.trim())
                .orElseThrow(() -> new IllegalArgumentException("Job with title '" + title.trim() + "' does not exist."));
        return "Job found: " + job.toString();
    }

    // Helper Methods
    private void validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Job title cannot be null or empty.");
        }
    }

    private void validateLocation(String location) {
        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException("Job location cannot be null or empty.");
        }
    }

    private boolean validateSalary(BigDecimal salary) {
        if (salary != null && salary.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Job salary cannot be negative.");
        }
        return true;
    }

    private boolean validateExperience(int experience) {
        if (experience < 0) {
            throw new IllegalArgumentException("Job experience cannot be negative.");
        }
        return true;
    }

    /* Frontend can use a dropdown for JobType: Full Time, Internship, Contract, Part Time, Remote */
    private void validateType(String type) {
        if (type==null || type.isBlank() || "Select".equals(type.trim())) {
            throw new IllegalArgumentException("Please select a Job Type from the dropdown.");
        }

        if (!validTypes.contains(type.trim())) {
            throw new IllegalArgumentException("Invalid Job Type. Please select a valid option from the dropdown.");
        }
    }

    /* Date is defaulty assigned */
}