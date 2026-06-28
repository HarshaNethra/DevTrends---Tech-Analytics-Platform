package com.project.marketanalyzer.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.marketanalyzer.entity.Company;

public interface CompanyRepo extends JpaRepository<Company, Integer> {
    boolean existsByName(String name);

    Optional<Company> findByName(String name);
}