package com.example.claimantsearch.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "claim", schema = "public")
@Data // Lombok: Auto-generates Getters, Setters, toString, equals, and hashCode
@NoArgsConstructor // Lombok: Auto-generates an empty constructor required by JPA
@AllArgsConstructor // Lombok: Auto-generates a constructor with all fields
@Builder // Lombok: Allows for clean object creation (e.g., Claim.builder().claimNumber("123").build())
public class Claim {

    @Id // Marks this as the Primary Key
    @Column(name = "claim_id", nullable = false)
    private Long id;

    @Column(name = "claim_number", length = 20)
    private String claimNumber;

    public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getClaimNumber() {
		return claimNumber;
	}

	public void setClaimNumber(String claimNumber) {
		this.claimNumber = claimNumber;
	}

	public Long getClaimStatusCode() {
		return claimStatusCode;
	}

	public void setClaimStatusCode(Long claimStatusCode) {
		this.claimStatusCode = claimStatusCode;
	}

	public LocalDateTime getIncidentDate() {
		return incidentDate;
	}

	public void setIncidentDate(LocalDateTime incidentDate) {
		this.incidentDate = incidentDate;
	}

	public LocalDateTime getIncidentReportedDate() {
		return incidentReportedDate;
	}

	public void setIncidentReportedDate(LocalDateTime incidentReportedDate) {
		this.incidentReportedDate = incidentReportedDate;
	}

	public String getExaminerCode() {
		return examinerCode;
	}

	public void setExaminerCode(String examinerCode) {
		this.examinerCode = examinerCode;
	}

	public String getOrg1Code() {
		return org1Code;
	}

	public void setOrg1Code(String org1Code) {
		this.org1Code = org1Code;
	}

	public String getStateCode() {
		return stateCode;
	}

	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	public Double getTotalPayoutOnIncident() {
		return totalPayoutOnIncident;
	}

	public void setTotalPayoutOnIncident(Double totalPayoutOnIncident) {
		this.totalPayoutOnIncident = totalPayoutOnIncident;
	}

	public LocalDateTime getEditDate() {
		return editDate;
	}

	public void setEditDate(LocalDateTime editDate) {
		this.editDate = editDate;
	}

	public String getActive() {
		return active;
	}

	public void setActive(String active) {
		this.active = active;
	}

	@Column(name = "claim_status_code")
    private Long claimStatusCode;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "claim_status_code", insertable = false, updatable = false)
	private ClaimantStatus statusEntity;

    public ClaimantStatus getStatusEntity() {
		return statusEntity;
	}

	public void setStatusEntity(ClaimantStatus statusEntity) {
		this.statusEntity = statusEntity;
	}

	@Column(name = "incident_date")
    private LocalDateTime incidentDate;

    @Column(name = "incident_reported_date")
    private LocalDateTime incidentReportedDate;

    // The examiner code links to the adjusting examiner
    @Column(name = "examiner_code", length = 10)
    private String examinerCode;

    // Mapped for the Organization column requirement
    @Column(name = "org1_code", length = 10)
    private String org1Code;

    // Mapped for the Loss State requirement
    @Column(name = "state_code", length = 2)
    private String stateCode;
   
    // Mapped for the Amount requirement in the UI
    @Column(name = "total_payout_on_incident")
    private Double totalPayoutOnIncident;

    @Column(name = "edit_date")
    private LocalDateTime editDate;
   
    @Column(name = "active", length = 1)
    private String active;

    // Note: We will handle the relationships (like connecting this to Claimant)
    // in the next steps once the base entities are established.
}