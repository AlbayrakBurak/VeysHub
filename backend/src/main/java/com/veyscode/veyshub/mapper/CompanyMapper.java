package com.veyscode.veyshub.mapper;

import com.veyscode.veyshub.dto.CompanyDto;
import com.veyscode.veyshub.entity.Company;

public class CompanyMapper {

    public static CompanyDto toCompanyDto(Company company) {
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


}
