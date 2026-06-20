package com.example.claimantsearch.controller;

import com.example.claimantsearch.entity.CoverageType;
import com.example.claimantsearch.repository.CoverageTypeRepository;
import com.example.claimantsearch.entity.Employer;
import com.example.claimantsearch.repository.EmployerRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/lookups")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class LookupController {

	@Autowired
     CoverageTypeRepository coverageTypeRepository;
	@Autowired
     EmployerRepository employerRepository;

    // 1. Dropdown API: Get all Insurance Types
    @GetMapping("/insurance-types")
    public ResponseEntity<List<Map<String, Object>>> getInsuranceTypes() {
        List<Map<String, Object>> response = coverageTypeRepository.findAll().stream()
            .map(coverage -> {
                Map<String, Object> map = new HashMap<>();
                map.put("insuranceType", coverage.getId());
                map.put("insuranceTypeDesc", coverage.getDescription());
                return map;
            })
            .collect(Collectors.toList());
           
        return ResponseEntity.ok(response);
    }

    // 2. Typeahead API: Search Employers by name
    @GetMapping("/employers/search")
    public ResponseEntity<List<Map<String, String>>> searchEmployers(@RequestParam String query) {
        List<Map<String, String>> response = employerRepository.findByNameContainingIgnoreCase(query).stream()
            .map(emp -> {
                Map<String, String> map = new HashMap<>();
                map.put("insured_id", emp.getId());
                map.put("insured", emp.getName() != null ? emp.getName() : "Unknown");
                return map;
            })
            .collect(Collectors.toList());
           
        return ResponseEntity.ok(response);
    }
}