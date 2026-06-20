package com.example.claimantsearch.repository;


import com.example.claimantsearch.entity.Employer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EmployerRepository extends JpaRepository<Employer, String> {
   
    // Spring Data JPA automatically writes the SQL for this based on the method name!
    // It translates to: SELECT * FROM employer WHERE LOWER(employer_name) LIKE LOWER('%searchTerm%')
    List<Employer> findByNameContainingIgnoreCase(String searchTerm);
}
