package com.example.claimantsearch.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.claimantsearch.entity.Claimant;

@Repository
public interface ClaimantRepository extends JpaRepository<Claimant, Long> {

}
