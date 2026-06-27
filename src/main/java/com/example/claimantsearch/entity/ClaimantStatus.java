package com.example.claimantsearch.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "claimant_status", schema = "public")
@Data
public class ClaimantStatus {

    @Id
    @Column(name = "claimant_status_code", nullable = false)
    private Long id;

    @Column(name = "claimant_status_desc", length = 30, nullable = false)
    private String description;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
    
}
