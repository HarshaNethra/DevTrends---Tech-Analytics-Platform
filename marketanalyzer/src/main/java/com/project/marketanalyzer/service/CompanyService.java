package com.project.marketanalyzer.service;

import org.springframework.stereotype.Service;

import com.project.marketanalyzer.exception.ResourceNotFoundException;
import com.project.marketanalyzer.exception.ResourceAlreadyExistsException;
import com.project.marketanalyzer.model.Company;
import com.project.marketanalyzer.repository.CompanyRepo;

import jakarta.transaction.Transactional;

@Service
public class CompanyService {
    private final CompanyRepo companyRepo;

    public CompanyService(CompanyRepo companyRepo) {
        this.companyRepo = companyRepo;
    }

    // Service Methods
    @Transactional
    public String setCompany(Company company) {
        String name=company.getName();
        validateName(name);
        name=name.trim();
        validateNameExists(name);
        company.setName(name);

        String website=company.getWebsite();
        validateWebsite(website);
        company.setWebsite(website.trim());

        String logo=company.getLogo();
        if(validateLogo(logo)) {
            company.setLogo(logo.trim());
        }

        companyRepo.save(company);

        return "Company saved successfully.";
    }

    @Transactional
    public String getCompanyByName(String name) {
        validateName(name);
        String trimmedName=name.trim();

        Company company = companyRepo.findByName(trimmedName)
                            .orElseThrow(() -> new ResourceNotFoundException("Company with name '" + trimmedName + "' does not exist."));
        
        return "Company Name: " + company.getName() + "\nWebsite: " + company.getWebsite() + "\nLogo: " + company.getLogo();
    }

    @Transactional
    public String updateCompanyByName(Company company) {
        String inputName = company.getName();
        validateName(inputName);
        String trimmedInputName = inputName.trim();
        Company existingCompany = companyRepo.findByName(trimmedInputName)
                            .orElseThrow(() -> new ResourceNotFoundException("Company with name '" + trimmedInputName + "' does not exist."));

        String inputWebsite = company.getWebsite();
        validateWebsite(inputWebsite);
        existingCompany.setWebsite(inputWebsite.trim());

        companyRepo.save(existingCompany);

        return "Company updated successfully.";
    }

    @Transactional
    public String updateCompanyLogoByName(String name, String logo) {
        validateName(name);
        String trimmedName=name.trim();
        Company existingCompany = companyRepo.findByName(trimmedName)
                            .orElseThrow(() -> new ResourceNotFoundException("Company with name '" + trimmedName + "' does not exist."));

        if(validateLogo(logo)) {
            existingCompany.setLogo(logo.trim());
            companyRepo.save(existingCompany);
            return "Logo updated successfully.";
        }
        
        throw new IllegalArgumentException("Company Logo is required.");
    }

    @Transactional
    public String updateCompanyName(String oldName, String newName) {
        validateName(oldName);
        String trimmedOldName = oldName.trim();
        Company existingCompany = companyRepo.findByName(trimmedOldName)
                            .orElseThrow(() -> new ResourceNotFoundException("Company with name '" + trimmedOldName + "' does not exist."));

        validateName(newName);
        String trimmedNewName = newName.trim();
        validateNameExists(trimmedNewName);
        existingCompany.setName(trimmedNewName);
        companyRepo.save(existingCompany);

        return "Name Updated Successfully.";
    }

    @Transactional
    public String deleteCompanyByName(String name) {
        validateName(name);
        String trimmedName=name.trim();
        Company company = companyRepo.findByName(trimmedName)
                            .orElseThrow(() -> new ResourceNotFoundException("Company with name '" + trimmedName + "' does not exist."));
        
        companyRepo.delete(company);
        return "Company deleted successfully.";
    }

    @Transactional
    public String deleteLogoByName(String name) {
        validateName(name);
        String trimmedName = name.trim();

        Company company = companyRepo.findByName(trimmedName)
                            .orElseThrow(() -> new ResourceNotFoundException("Company with name '" + trimmedName + "' does not exist."));
        company.setLogo(null);

        return "Logo removed successfully.";
    }

    // Helper Methods
    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Company name is required.");
        }
    }

    private void validateNameExists(String name) {
        if(companyRepo.existsByName(name)) {
            throw new ResourceAlreadyExistsException("Company with the same name already exists.");
        }
    }

    private void validateWebsite(String website) {
        if (website == null || website.isBlank()) {
            throw new IllegalArgumentException("Company website is required.");
        }
    }

    private boolean validateLogo(String logo) {
        if (logo == null || logo.isBlank()) {
            return false;
        }
        return true;
    }
}