package com.foxinsurance.jpa.policy;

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

	protected Policy() {
	}

	public Policy(String c, String t, double p) {
		customerName = c;
		productType = t;
		premium = p;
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
}
