package com.veyscode.veyshub.repository;

import com.veyscode.veyshub.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {
    
    // Find companies by status
    List<Company> findByStatus(Company.CompanyStatus status);
    
    // Find companies by name (case insensitive)
    List<Company> findByNameContainingIgnoreCase(String name);
    
    // Find companies by contact person
    List<Company> findByContactPersonContainingIgnoreCase(String contactPerson);
    
    // Find companies by email
    List<Company> findByEmailContainingIgnoreCase(String email);
    
    // Count companies by status
    long countByStatus(Company.CompanyStatus status);
    
    // Find active companies
    @Query("SELECT c FROM Company c WHERE c.status = 'ACTIVE' ORDER BY c.name ASC")
    List<Company> findActiveCompanies();
    
    // Find companies with projects
    @Query("SELECT DISTINCT c FROM Company c JOIN c.projects p")
    List<Company> findCompaniesWithProjects();
}
