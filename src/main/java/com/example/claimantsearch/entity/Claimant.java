package com.example.claimantsearch.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "claimant", schema = "public")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Claimant {

    @Id
    @Column(name = "claimant_id", nullable = false)
    private Long id;

    // The foreign key linking back to the Claim table
    @Column(name = "claim_id", nullable = false)
    private Long claimId;

    @Column(name = "claimant_name", length = 80)
    private String claimantName;

    @Column(name = "first_name", length = 15)
    private String firstName;

    @Column(name = "last_name", length = 30)
    private String lastName;

    @Column(name = "suffix", length = 30)
    private String suffix;

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getClaimId() {
		return claimId;
	}

	public void setClaimId(Long claimId) {
		this.claimId = claimId;
	}

	public String getClaimantName() {
		return claimantName;
	}

	public void setClaimantName(String claimantName) {
		this.claimantName = claimantName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getSuffix() {
		return suffix;
	}

	public void setSuffix(String suffix) {
		this.suffix = suffix;
	}

	public String getSsn() {
		return ssn;
	}

	public void setSsn(String ssn) {
		this.ssn = ssn;
	}

	public Long getClaimantStatusCode() {
		return claimantStatusCode;
	}

	public void setClaimantStatusCode(Long claimantStatusCode) {
		this.claimantStatusCode = claimantStatusCode;
	}

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	public LocalDateTime getEditDate() {
		return editDate;
	}

	public void setEditDate(LocalDateTime editDate) {
		this.editDate = editDate;
	}

	@Column(name = "ssn", length = 9)
    private String ssn;

    @Column(name = "claimant_status_code", nullable = false)
    private Long claimantStatusCode;

    @Column(name = "active", length = 1)
    private String active;
   
    @Column(name = "edit_date")
    private LocalDateTime editDate;
}