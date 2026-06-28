package com.project.marketanalyzer.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.marketanalyzer.model.Job;

public interface JobRepo extends JpaRepository<Job, Integer> {
    
}