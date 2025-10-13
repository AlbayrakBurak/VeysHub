package com.veyscode.veyshub.v1.service;

import com.veyscode.veyshub.v1.dto.CompanyDto;
import com.veyscode.veyshub.v1.entity.Company;
import com.veyscode.veyshub.common.exception.CompanyNotFoundException;
import com.veyscode.veyshub.v1.mapper.CompanyMapper;
import com.veyscode.veyshub.v1.repository.CompanyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CompanyService {

    private final CompanyMapper companyMapper;

    public CompanyService(CompanyRepository companyRepository, CompanyMapper companyMapper) {
        this.companyRepository = companyRepository;
        this.companyMapper= companyMapper;
    }

    private final CompanyRepository companyRepository;


    @Transactional(readOnly = true)
    public List<CompanyDto> getAllCompanies() {
        return companyRepository.findAll()
                .stream()
                .map(companyMapper::toCompanyDto)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public List<CompanyDto> getCompaniesByStatus(Company.CompanyStatus status) {
        return companyRepository.findByStatus(status)
                .stream()
                .map(companyMapper::toCompanyDto)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public List<CompanyDto> getActiveCompanies() {
        return companyRepository.findActiveCompanies()
                .stream()
                .map(companyMapper::toCompanyDto)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public CompanyDto getCompanyById(Long id) {
        return companyMapper.toCompanyDto(findCompany(id));
    }
    @Transactional
    public CompanyDto createCompany(CompanyDto companyDto) {
        Company company = companyMapper.convertToEntity(companyDto);
        Company savedCompany = companyRepository.save(company);
        return companyMapper.toCompanyDto(savedCompany);
    }
    @Transactional
    public CompanyDto updateCompany(Long id, CompanyDto companyDto) {
        Company company = companyRepository.findById(id).orElseThrow();
        company.updateFromDto(companyDto);
        companyRepository.save(company);
        return companyMapper.toCompanyDto(company);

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
                .map(companyMapper::toCompanyDto)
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
    public Company findCompany(Long id) {
        return companyRepository.findById(id)
                .orElseThrow( ()->new CompanyNotFoundException("Company not found with id " +id));
    }

}
