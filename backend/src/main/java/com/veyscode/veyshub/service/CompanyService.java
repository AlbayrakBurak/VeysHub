package com.veyscode.veyshub.service;

import com.veyscode.veyshub.dto.CompanyDto;
import com.veyscode.veyshub.entity.Company;
import com.veyscode.veyshub.exception.CompanyNotFoundException;
import com.veyscode.veyshub.mapper.CompanyMapper;
import com.veyscode.veyshub.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CompanyService {
    
    @Autowired
    private CompanyRepository companyRepository;
    
    public List<CompanyDto> getAllCompanies() {
        return companyRepository.findAll()
                .stream()
                .map(CompanyMapper::toCompanyDto)
                .collect(Collectors.toList());
    }
    
    public List<CompanyDto> getCompaniesByStatus(Company.CompanyStatus status) {
        return companyRepository.findByStatus(status)
                .stream()
                .map(CompanyMapper::toCompanyDto)
                .collect(Collectors.toList());
    }
    
    public List<CompanyDto> getActiveCompanies() {
        return companyRepository.findActiveCompanies()
                .stream()
                .map(CompanyMapper::toCompanyDto)
                .collect(Collectors.toList());
    }
    
    public CompanyDto getCompanyById(Long id) {
        return CompanyMapper.toCompanyDto(findCompany(id));
    }
    
    public CompanyDto createCompany(CompanyDto companyDto) {
        Company company = convertToEntity(companyDto);
        Company savedCompany = companyRepository.save(company);
        return CompanyMapper.toCompanyDto(savedCompany);
    }
    
    public CompanyDto updateCompany(Long id, CompanyDto companyDto) {
        Company company = companyRepository.findById(id).orElseThrow();
        company.updateFromDto(companyDto);
        companyRepository.save(company);
        return CompanyMapper.toCompanyDto(company);

    }
    
    public void deleteCompany(Long id) {
        Company company = findCompany(id);
            companyRepository.delete(company);

    }
    
    public List<CompanyDto> searchCompanies(String searchTerm) {
        List<Company> companies = companyRepository.findByNameContainingIgnoreCase(searchTerm);
        companies.addAll(companyRepository.findByContactPersonContainingIgnoreCase(searchTerm));
        companies.addAll(companyRepository.findByEmailContainingIgnoreCase(searchTerm));
        
        return companies.stream()
                .distinct()
                .map(CompanyMapper::toCompanyDto)
                .collect(Collectors.toList());
    }
    
    public long getCompanyCountByStatus(Company.CompanyStatus status) {
        return companyRepository.countByStatus(status);
    }
    
    public long getTotalCompanyCount() {
        return companyRepository.count();
    }
    
    //helper methods
    public Company findCompany(Long id) {
        return companyRepository.findById(id)
                .orElseThrow( ()->new CompanyNotFoundException("Company not found with id " +id));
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
