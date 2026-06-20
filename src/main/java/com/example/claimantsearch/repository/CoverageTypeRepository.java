package com.example.claimantsearch.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.claimantsearch.entity.CoverageType;

public interface CoverageTypeRepository extends JpaRepository<CoverageType,Long> {

}
