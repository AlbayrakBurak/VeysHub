package com.veyscode.veyshub.service;

import com.veyscode.veyshub.dto.CompanyDto;
import com.veyscode.veyshub.entity.Company;
import com.veyscode.veyshub.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class CompanyService {
    
    @Autowired
    private CompanyRepository companyRepository;
    
    public List<CompanyDto> getAllCompanies() {
        return companyRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<CompanyDto> getCompaniesByStatus(Company.CompanyStatus status) {
        return companyRepository.findByStatus(status)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<CompanyDto> getActiveCompanies() {
        return companyRepository.findActiveCompanies()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public Optional<CompanyDto> getCompanyById(Long id) {
        return companyRepository.findById(id)
                .map(this::convertToDto);
    }
    
    public CompanyDto createCompany(CompanyDto companyDto) {
        Company company = convertToEntity(companyDto);
        Company savedCompany = companyRepository.save(company);
        return convertToDto(savedCompany);
    }
    
    public Optional<CompanyDto> updateCompany(Long id, CompanyDto companyDto) {
        return companyRepository.findById(id)
                .map(existingCompany -> {
                    existingCompany.setName(companyDto.getName());
                    existingCompany.setContactPerson(companyDto.getContactPerson());
                    existingCompany.setEmail(companyDto.getEmail());
                    existingCompany.setPhone(companyDto.getPhone());
                    existingCompany.setAddress(companyDto.getAddress());
                    existingCompany.setWebsite(companyDto.getWebsite());
                    existingCompany.setTaxNumber(companyDto.getTaxNumber());
                    existingCompany.setNotes(companyDto.getNotes());
                    existingCompany.setStatus(companyDto.getStatus());
                    
                    Company updatedCompany = companyRepository.save(existingCompany);
                    return convertToDto(updatedCompany);
                });
    }
    
    public boolean deleteCompany(Long id) {
        if (companyRepository.existsById(id)) {
            companyRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    public List<CompanyDto> searchCompanies(String searchTerm) {
        List<Company> companies = companyRepository.findByNameContainingIgnoreCase(searchTerm);
        companies.addAll(companyRepository.findByContactPersonContainingIgnoreCase(searchTerm));
        companies.addAll(companyRepository.findByEmailContainingIgnoreCase(searchTerm));
        
        return companies.stream()
                .distinct()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public long getCompanyCountByStatus(Company.CompanyStatus status) {
        return companyRepository.countByStatus(status);
    }
    
    public long getTotalCompanyCount() {
        return companyRepository.count();
    }
    
    // Helper methods
    private CompanyDto convertToDto(Company company) {
        CompanyDto dto = new CompanyDto();
        dto.setId(company.getId());
        dto.setName(company.getName());
        dto.setContactPerson(company.getContactPerson());
        dto.setEmail(company.getEmail());
        dto.setPhone(company.getPhone());
        dto.setAddress(company.getAddress());
        dto.setWebsite(company.getWebsite());
        dto.setTaxNumber(company.getTaxNumber());
        dto.setNotes(company.getNotes());
        dto.setStatus(company.getStatus());
        dto.setCreatedAt(company.getCreatedAt());
        dto.setUpdatedAt(company.getUpdatedAt());
        return dto;
    }
    
    private Company convertToEntity(CompanyDto dto) {
        Company company = new Company();
        company.setName(dto.getName());
        company.setContactPerson(dto.getContactPerson());
        company.setEmail(dto.getEmail());
        company.setPhone(dto.getPhone());
        company.setAddress(dto.getAddress());
        company.setWebsite(dto.getWebsite());
        company.setTaxNumber(dto.getTaxNumber());
        company.setNotes(dto.getNotes());
        company.setStatus(dto.getStatus() != null ? dto.getStatus() : Company.CompanyStatus.ACTIVE);
        return company;
    }
}
