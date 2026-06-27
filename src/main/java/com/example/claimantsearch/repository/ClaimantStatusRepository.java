package com.example.claimantsearch.repository;


import com.example.claimantsearch.entity.ClaimantStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClaimantStatusRepository extends JpaRepository<ClaimantStatus, Long> {
}