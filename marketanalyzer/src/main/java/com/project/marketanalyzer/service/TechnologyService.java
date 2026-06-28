package com.project.marketanalyzer.service;

import org.springframework.stereotype.Service;

import com.project.marketanalyzer.exception.ResourceNotFoundException;
import com.project.marketanalyzer.exception.ResourceAlreadyExistsException;
import com.project.marketanalyzer.model.Technology;
import com.project.marketanalyzer.repository.TechnologyRepo;

import jakarta.transaction.Transactional;

@Service
public class TechnologyService {
    private final TechnologyRepo technologyRepo;

    public TechnologyService(TechnologyRepo technologyRepo) {
        this.technologyRepo = technologyRepo;
    }

    // Service Methods
    @Transactional
    public String setTechnology(Technology technology) {
        String name = technology.getName();
        validateName(name);
        name = name.trim();
        validateNameExists(name);
        technology.setName(name);

        String category = technology.getCategory();
        validateCategory(category);
        technology.setCategory(category.trim());

        technologyRepo.save(technology);

        return "Technology saved successfully!";
    }

    @Transactional
    public String getTechnologyByName(String name) {
        validateName(name);
        String trimmedName = name.trim();

        Technology technology = technologyRepo.findByName(trimmedName)
                            .orElseThrow(() -> new ResourceNotFoundException("Technology with name '" + trimmedName + "' does not exist."));
        
        return "Technology Name: " + technology.getName() + "\nCategory: " + technology.getCategory();
    }

    @Transactional
    public String updateTechnologyByName(Technology technology) {
        String inputName = technology.getName();
        validateName(inputName);
        String trimmedInputName = inputName.trim();
        Technology existingTechnology = technologyRepo.findByName(trimmedInputName)
                            .orElseThrow(() -> new ResourceNotFoundException("Technology with name '" + trimmedInputName + "' does not exist."));

        String inputCategory = technology.getCategory();
        validateCategory(inputCategory);
        existingTechnology.setCategory(inputCategory.trim());

        technologyRepo.save(existingTechnology);

        return "Technology updated successfully.";
    }

    @Transactional
    public String updateTechnologyName(String oldName, String newName) {
        validateName(oldName);
        String trimmedOldName = oldName.trim();
        Technology existingTechnology = technologyRepo.findByName(trimmedOldName)
                            .orElseThrow(() -> new ResourceNotFoundException("Technology with name '" + trimmedOldName + "' does not exist."));
        
        validateName(newName);
        String trimmedNewName = newName.trim();
        validateNameExists(trimmedNewName);
        existingTechnology.setName(trimmedNewName);
        technologyRepo.save(existingTechnology);

        return "Name Updated Successfully.";
    }

    @Transactional
    public String deleteTechnologyByName(String name) {
        validateName(name);
        String trimmedName=name.trim();
        Technology technology = technologyRepo.findByName(trimmedName)
                            .orElseThrow(() -> new ResourceNotFoundException("Technology with name '" + trimmedName + "' does not exist."));
        
        technologyRepo.delete(technology);
        return "Technology deleted successfully.";
    }

    // Helper Methods
    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Technology name is required.");
        }
    }

    private void validateNameExists(String name) {
        if(technologyRepo.existsByName(name)) {
            throw new ResourceAlreadyExistsException("Technology with the same name already exists.");
        }
    }

    private void validateCategory(String category) {
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Technology category is required.");
        }
    }
}