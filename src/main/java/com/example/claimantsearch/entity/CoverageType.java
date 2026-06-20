package com.example.claimantsearch.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "coverage_type", schema = "public")
@Data
public class CoverageType {

    @Id
    @Column(name = "coverage_type_id", nullable = false)
    private Long id;

    @Column(name = "coverage_type_desc", length = 30, nullable = false)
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