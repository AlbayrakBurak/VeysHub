package com.veyscode.veyshub.v1.controller;

import com.veyscode.veyshub.v1.dto.CompanyDto;
import com.veyscode.veyshub.v1.entity.Company;
import com.veyscode.veyshub.v1.service.CompanyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
@CrossOrigin(origins = "*")
public class CompanyController {

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }
    private final CompanyService companyService;
    
    @GetMapping
    public List<CompanyDto> getAllCompanies() {

        return  companyService.getAllCompanies();
    }
    
    @GetMapping("/active")
    public List<CompanyDto> getActiveCompanies() {
        return companyService.getActiveCompanies();
    }
    
    @GetMapping("/status/{status}")
    public List<CompanyDto> getCompaniesByStatus(@PathVariable Company.CompanyStatus status) {
        return companyService.getCompaniesByStatus(status);
    }
    
    @GetMapping("/{id}")
    public CompanyDto getCompanyById(@PathVariable Long id) {
        return companyService.getCompanyById(id);
    }
    
    @PostMapping
    public CompanyDto createCompany(@Valid @RequestBody CompanyDto companyDto) {
        return  companyService.createCompany(companyDto);
    }
    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/{id}")
    public CompanyDto updateCompany(@PathVariable Long id, @Valid @RequestBody CompanyDto companyDto) {
       return companyService.updateCompany(id, companyDto);
    }
    @ResponseStatus(HttpStatus.OK)
    @DeleteMapping("/{id}")
    public void deleteCompany(@PathVariable Long id) {
        companyService.deleteCompany(id);
    }
    
    @GetMapping("/search")
    public List<CompanyDto> searchCompanies(@RequestParam String q) {
        return companyService.searchCompanies(q);
    }
    
    @GetMapping("/stats/count")
    public Long getCompanyCount() {
        return companyService.getTotalCompanyCount();
    }
    
    @GetMapping("/stats/count/{status}")
    public Long getCompanyCountByStatus(@PathVariable Company.CompanyStatus status) {
        return  companyService.getCompanyCountByStatus(status);
    }
}
