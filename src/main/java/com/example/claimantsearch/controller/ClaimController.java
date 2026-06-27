package com.example.claimantsearch.controller;
import com.example.claimantsearch.entity.Claim;
import com.example.claimantsearch.service.ClaimService;
import com.example.claimantsearch.service.ExportService;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/claims")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ClaimController {

	@Autowired
    ClaimService claimService;
	@Autowired
    ExportService exportService; // Inject the new export service

	   @GetMapping
	    public ResponseEntity<Map<String, Object>> getClaims(
	            @RequestParam(required = false) List<Long> status,
	            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dolStart,
	            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dolEnd,
	            @RequestParam(required = false) Double minAmount,
	            @RequestParam(required = false) Double maxAmount,
	            @RequestParam(defaultValue = "1") int page,
	            @RequestParam(defaultValue = "20") int pageSize,
	            @RequestParam(required = false) String sort) {

	        Page<Claim> claimPage = claimService.searchClaims(
	                status, dolStart, dolEnd, minAmount, maxAmount, page, pageSize, sort
	        );

	        // --- NEW LOGIC: Format the Output ---
	        List<Map<String, Object>> formattedItems = claimPage.getContent().stream().map(claim -> {
	            Map<String, Object> map = new HashMap<>();
	           
	            map.put("id", claim.getId());
	            map.put("claimNumber", claim.getClaimNumber());
	           
	            // MAGIC LINE: Fetching the description text instead of the integer ID
	            map.put("status", claim.getStatusEntity() != null ? claim.getStatusEntity().getDescription() : "Unknown");
	           
	            map.put("incidentDate", claim.getIncidentDate());
	            map.put("stateCode", claim.getStateCode());
	            map.put("totalPayoutOnIncident", claim.getTotalPayoutOnIncident());
	           
	            return map;
	        }).collect(Collectors.toList());

	        Map<String, Object> response = new HashMap<>();
	        // Send the formatted list instead of the raw database objects
	        response.put("items", formattedItems);
	        response.put("page", page);
	        response.put("pageSize", claimPage.getSize());
	        response.put("total", claimPage.getTotalElements());

	        return ResponseEntity.ok(response);
	    }


    // NEW EXPORT ENDPOINT

    @GetMapping("/export")
    public ResponseEntity<byte[]> exportClaims(
            @RequestParam(required = false) List<Long> status,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dolStart,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dolEnd,
            @RequestParam(required = false) Double minAmount,
            @RequestParam(required = false) Double maxAmount) {

        // Get the CSV bytes
        byte[] csvData = exportService.exportClaimsToCsv(status, dolStart, dolEnd, minAmount, maxAmount);

        // Tell the browser this is a file download
        HttpHeaders headers = new HttpHeaders();
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=claims_export.csv");
        headers.setContentType(MediaType.parseMediaType("text/csv"));

        return ResponseEntity.ok()
                .headers(headers)
                .body(csvData);
    }
}