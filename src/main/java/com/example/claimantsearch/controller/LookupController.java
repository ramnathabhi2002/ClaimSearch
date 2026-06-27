package com.example.claimantsearch.controller;

import com.example.claimantsearch.entity.CoverageType;
import com.example.claimantsearch.repository.CoverageTypeRepository;
import com.example.claimantsearch.entity.Employer;
import com.example.claimantsearch.repository.EmployerRepository;
import com.example.claimantsearch.entity.ClaimantStatus;
import com.example.claimantsearch.repository.ClaimantStatusRepository;
import com.example.claimantsearch.entity.Underwriter;
import com.example.claimantsearch.repository.UnderwriterRepository;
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
	@Autowired
	ClaimantStatusRepository claimantStatusRepository;
	@Autowired
	UnderwriterRepository underwriterRepository;

	// --- DROPDOWNS ---

	@GetMapping("/insurance-types")
	public ResponseEntity<List<Map<String, Object>>> getInsuranceTypes() {
		List<Map<String, Object>> response = coverageTypeRepository.findAll().stream().map(coverage -> {
			Map<String, Object> map = new HashMap<>();
			map.put("insuranceType", coverage.getId());
			map.put("insuranceTypeDesc", coverage.getDescription());
			return map;
		}).collect(Collectors.toList());
		return ResponseEntity.ok(response);
	}

	@GetMapping("/statuses")
	public ResponseEntity<List<Map<String, Object>>> getStatuses() {
		List<Map<String, Object>> response = claimantStatusRepository.findAll().stream().map(status -> {
			Map<String, Object> map = new HashMap<>();
			map.put("statusCode", status.getId());
			map.put("statusDesc", status.getDescription());
			return map;
		}).collect(Collectors.toList());
		return ResponseEntity.ok(response);
	}

	// --- TYPEAHEADS (AJAX) ---

	@GetMapping("/employers/search")
	public ResponseEntity<List<Map<String, String>>> searchEmployers(@RequestParam String query) {
		List<Map<String, String>> response = employerRepository.findByNameContainingIgnoreCase(query).stream()
				.map(emp -> {
					Map<String, String> map = new HashMap<>();
					map.put("insured_id", emp.getId());
					map.put("insured", emp.getName() != null ? emp.getName() : "Unknown");
					return map;
				}).collect(Collectors.toList());
		return ResponseEntity.ok(response);
	}

	@GetMapping("/underwriters/search")
	public ResponseEntity<List<Map<String, String>>> searchUnderwriters(@RequestParam String query) {
		List<Map<String, String>> response = underwriterRepository.findByNameContainingIgnoreCase(query).stream()
				.map(uw -> {
					Map<String, String> map = new HashMap<>();
					map.put("underwriter_id", uw.getId());
					map.put("underwriter_name", uw.getName() != null ? uw.getName() : "Unknown");
					return map;
				}).collect(Collectors.toList());
		return ResponseEntity.ok(response);
	}
}