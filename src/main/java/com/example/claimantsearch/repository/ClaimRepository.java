package com.example.claimantsearch.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.example.claimantsearch.entity.Claim;

public interface ClaimRepository extends JpaRepository<Claim,Long>,JpaSpecificationExecutor<Claim> {
	

}
