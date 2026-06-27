package com.example.claimantsearch.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "underwriter", schema = "public")
@Data
public class Underwriter {

    @Id
    @Column(name = "underwriter_id", length = 20, nullable = false)
    private String id;

    @Column(name = "underwriter_name", length = 80)
    private String name;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
    
}