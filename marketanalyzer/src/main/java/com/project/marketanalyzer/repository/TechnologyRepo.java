package com.project.marketanalyzer.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.marketanalyzer.entity.Technology;

public interface TechnologyRepo extends JpaRepository<Technology, Integer> {
    boolean existsByName(String name);

    Optional<Technology> findByName(String name);
}