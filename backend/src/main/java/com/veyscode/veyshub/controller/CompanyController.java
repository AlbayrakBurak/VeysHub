package com.veyscode.veyshub.controller;

import com.veyscode.veyshub.dto.CompanyDto;
import com.veyscode.veyshub.entity.Company;
import com.veyscode.veyshub.service.CompanyService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/companies")
@CrossOrigin(origins = "*")
public class CompanyController {
    
    @Autowired
    private CompanyService companyService;
    
    @GetMapping
    public ResponseEntity<List<CompanyDto>> getAllCompanies() {
        List<CompanyDto> companies = companyService.getAllCompanies();
        return ResponseEntity.ok(companies);
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<CompanyDto>> getActiveCompanies() {
        List<CompanyDto> companies = companyService.getActiveCompanies();
        return ResponseEntity.ok(companies);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<CompanyDto>> getCompaniesByStatus(@PathVariable Company.CompanyStatus status) {
        List<CompanyDto> companies = companyService.getCompaniesByStatus(status);
        return ResponseEntity.ok(companies);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CompanyDto> getCompanyById(@PathVariable Long id) {
        Optional<CompanyDto> company = companyService.getCompanyById(id);
        return company.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<CompanyDto> createCompany(@Valid @RequestBody CompanyDto companyDto) {
        try {
            CompanyDto createdCompany = companyService.createCompany(companyDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdCompany);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CompanyDto> updateCompany(@PathVariable Long id, @Valid @RequestBody CompanyDto companyDto) {
        Optional<CompanyDto> updatedCompany = companyService.updateCompany(id, companyDto);
        return updatedCompany.map(ResponseEntity::ok)
                           .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompany(@PathVariable Long id) {
        boolean deleted = companyService.deleteCompany(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<CompanyDto>> searchCompanies(@RequestParam String q) {
        List<CompanyDto> companies = companyService.searchCompanies(q);
        return ResponseEntity.ok(companies);
    }
    
    @GetMapping("/stats/count")
    public ResponseEntity<Long> getCompanyCount() {
        long count = companyService.getTotalCompanyCount();
        return ResponseEntity.ok(count);
    }
    
    @GetMapping("/stats/count/{status}")
    public ResponseEntity<Long> getCompanyCountByStatus(@PathVariable Company.CompanyStatus status) {
        long count = companyService.getCompanyCountByStatus(status);
        return ResponseEntity.ok(count);
    }
}
