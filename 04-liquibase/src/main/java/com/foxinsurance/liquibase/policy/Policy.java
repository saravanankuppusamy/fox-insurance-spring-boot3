package com.foxinsurance.liquibase.policy;

import jakarta.persistence.*;

@Entity
@Table(name = "policies")
public class Policy {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String customerName;
	private String productType;
	private double premium;
	private String status;

	protected Policy() {
	}

	public Long getId() {
		return id;
	}

	public String getCustomerName() {
		return customerName;
	}

	public String getProductType() {
		return productType;
	}

	public double getPremium() {
		return premium;
	}

	public String getStatus() {
		return status;
	}
}