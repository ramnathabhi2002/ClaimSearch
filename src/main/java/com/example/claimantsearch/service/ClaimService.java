package com.example.claimantsearch.service;

import com.example.claimantsearch.entity.Claim;
import com.example.claimantsearch.repository.ClaimRepository;
import com.example.claimantsearch.specification.ClaimSpecification;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor // Lombok automatically creates a constructor to inject our repository
public class ClaimService {
	@Autowired
	ClaimRepository claimRepository;

	public Page<Claim> searchClaims(List<Long> statusCodes, LocalDateTime dolStart, LocalDateTime dolEnd,
			Double minAmount, Double maxAmount, int page, int pageSize, String sortParam) {

		// 1. Build the dynamic WHERE clause using the Specification we created
		Specification<Claim> spec = ClaimSpecification.buildSearchSpecification(statusCodes, dolStart, dolEnd,
				minAmount, maxAmount);

		// 2. Parse the Sorting parameter
		// The API contract expects "field:asc|desc" (e.g., "incidentDate:desc")
		Sort sort = Sort.unsorted();
		if (sortParam != null && sortParam.contains(":")) {
			String[] split = sortParam.split(":");
			String field = split[0];
			Sort.Direction direction = split[1].equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
			sort = Sort.by(direction, field);
		}

		// 3. Handle Pagination
		// CRITICAL: The API contract says the frontend sends a 1-based page number (1,
		// 2, 3...)
		// But Spring Data JPA uses 0-based pagination (0, 1, 2...).
		// We must subtract 1 here so the frontend gets the correct data.
		int springPage = (page > 0) ? page - 1 : 0;

		// Ensure page size doesn't exceed the max 100 limit defined in the requirements
		int safePageSize = Math.min(pageSize, 100);

		Pageable pageable = PageRequest.of(springPage, safePageSize, sort);

		// 4. Execute the query and return the paginated results
		return claimRepository.findAll(spec, pageable);
	}
}
