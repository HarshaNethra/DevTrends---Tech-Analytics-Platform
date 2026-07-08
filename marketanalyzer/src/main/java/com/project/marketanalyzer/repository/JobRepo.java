package com.project.marketanalyzer.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.marketanalyzer.entity.Job;

public interface JobRepo extends JpaRepository<Job, Integer> {
    Optional<Job> findByTitle(String name);
}