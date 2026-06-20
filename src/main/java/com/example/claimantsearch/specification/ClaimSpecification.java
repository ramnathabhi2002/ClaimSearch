package com.example.claimantsearch.specification;


import com.example.claimantsearch.entity.Claim;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ClaimSpecification {

    public static Specification<Claim> buildSearchSpecification(
            List<Long> statusCodes,
            LocalDateTime dolStart,
            LocalDateTime dolEnd,
            Double minAmount,
            Double maxAmount) {
       
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Filter by an array of Status Codes (e.g., Open, Reopened)
            if (statusCodes != null && !statusCodes.isEmpty()) {
                predicates.add(root.get("claimStatusCode").in(statusCodes));
            }

            // Filter strictly by Incident Date (Date of Loss) range
            if (dolStart != null && dolEnd != null) {
                predicates.add(criteriaBuilder.between(root.get("incidentDate"), dolStart, dolEnd));
            } else if (dolStart != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("incidentDate"), dolStart));
            } else if (dolEnd != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("incidentDate"), dolEnd));
            }

            // Filter by Amount range
            if (minAmount != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("totalPayoutOnIncident"), minAmount));
            }
            if (maxAmount != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("totalPayoutOnIncident"), maxAmount));
            }

            // Combine all the predicates with 'AND'
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
