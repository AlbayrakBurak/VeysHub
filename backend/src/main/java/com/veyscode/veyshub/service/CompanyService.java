package com.veyscode.veyshub.service;

import com.veyscode.veyshub.dto.CompanyDto;
import com.veyscode.veyshub.entity.Company;
import com.veyscode.veyshub.exception.CompanyNotFoundException;
import com.veyscode.veyshub.mapper.CompanyMapper;
import com.veyscode.veyshub.repository.CompanyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CompanyService {
    
    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    private final CompanyRepository companyRepository;

    @Transactional(readOnly = true)
    public List<CompanyDto> getAllCompanies() {
        return companyRepository.findAll()
                .stream()
                .map(CompanyMapper::toCompanyDto)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public List<CompanyDto> getCompaniesByStatus(Company.CompanyStatus status) {
        return companyRepository.findByStatus(status)
                .stream()
                .map(CompanyMapper::toCompanyDto)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public List<CompanyDto> getActiveCompanies() {
        return companyRepository.findActiveCompanies()
                .stream()
                .map(CompanyMapper::toCompanyDto)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public CompanyDto getCompanyById(Long id) {
        return CompanyMapper.toCompanyDto(findCompany(id));
    }
    @Transactional
    public CompanyDto createCompany(CompanyDto companyDto) {
        Company company = CompanyMapper.convertToEntity(companyDto);
        Company savedCompany = companyRepository.save(company);
        return CompanyMapper.toCompanyDto(savedCompany);
    }
    @Transactional
    public CompanyDto updateCompany(Long id, CompanyDto companyDto) {
        Company company = companyRepository.findById(id).orElseThrow();
        company.updateFromDto(companyDto);
        companyRepository.save(company);
        return CompanyMapper.toCompanyDto(company);

    }
    @Transactional
    public void deleteCompany(Long id) {
        Company company = findCompany(id);
            companyRepository.delete(company);

    }
    @Transactional(readOnly = true)
    public List<CompanyDto> searchCompanies(String searchTerm) {
        List<Company> companies = companyRepository.findByNameContainingIgnoreCase(searchTerm);
        companies.addAll(companyRepository.findByContactPersonContainingIgnoreCase(searchTerm));
        companies.addAll(companyRepository.findByEmailContainingIgnoreCase(searchTerm));
        
        return companies.stream()
                .distinct()
                .map(CompanyMapper::toCompanyDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public long getCompanyCountByStatus(Company.CompanyStatus status) {
        return companyRepository.countByStatus(status);
    }
    @Transactional(readOnly = true)
    public long getTotalCompanyCount() {
        return companyRepository.count();
    }
    
    //helper methods
    private Company findCompany(Long id) {
        return companyRepository.findById(id)
                .orElseThrow( ()->new CompanyNotFoundException("Company not found with id " +id));
    }

}
