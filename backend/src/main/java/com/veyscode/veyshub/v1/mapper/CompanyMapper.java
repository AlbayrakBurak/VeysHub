package com.veyscode.veyshub.v1.mapper;

import com.veyscode.veyshub.v1.dto.CompanyDto;
import com.veyscode.veyshub.v1.entity.Company;
import org.springframework.stereotype.Component;

@Component
public class CompanyMapper {

    public  CompanyDto toCompanyDto(Company company) {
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

    public  Company convertToEntity(CompanyDto dto) {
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
