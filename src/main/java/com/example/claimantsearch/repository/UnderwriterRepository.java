package com.example.claimantsearch.repository;


import com.example.claimantsearch.entity.Underwriter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UnderwriterRepository extends JpaRepository<Underwriter, String> {
    // Custom method for the typeahead search
    List<Underwriter> findByNameContainingIgnoreCase(String searchTerm);
}