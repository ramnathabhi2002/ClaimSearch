package com.example.claimantsearch.service;

import com.example.claimantsearch.entity.Claim;
import com.example.claimantsearch.repository.ClaimRepository;
import com.example.claimantsearch.specification.ClaimSpecification;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExportService {
	
    @Autowired
    ClaimRepository claimRepository;

    public byte[] exportClaimsToCsv(
            List<Long> statusCodes,
            LocalDateTime dolStart,
            LocalDateTime dolEnd,
            Double minAmount,
            Double maxAmount) {

        // 1. Build the dynamic WHERE clause (Reusing your existing logic!)
        Specification<Claim> spec = ClaimSpecification.buildSearchSpecification(
                statusCodes, dolStart, dolEnd, minAmount, maxAmount
        );

        // 2. Fetch ALL matching records (No pagination)
        List<Claim> claims = claimRepository.findAll(spec);

        // 3. Build the CSV String
        StringBuilder csvBuilder = new StringBuilder();
        // Add the Header Row
        csvBuilder.append("Claim Number,Status Code,Incident Date,State,Amount\n");

        // Add the Data Rows
        for (Claim claim : claims) {
            csvBuilder.append(claim.getClaimNumber() != null ? claim.getClaimNumber() : "").append(",")
                      .append(claim.getClaimStatusCode() != null ? claim.getClaimStatusCode() : "").append(",")
                      .append(claim.getIncidentDate() != null ? claim.getIncidentDate().toString() : "").append(",")
                      .append(claim.getStateCode() != null ? claim.getStateCode() : "").append(",")
                      .append(claim.getTotalPayoutOnIncident() != null ? claim.getTotalPayoutOnIncident() : 0.0).append("\n");
        }

        // 4. Convert the string to bytes for the HTTP response
        return csvBuilder.toString().getBytes();
    }
}