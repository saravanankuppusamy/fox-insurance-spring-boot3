package com.foxinsurance.app.policy;

import jakarta.persistence.*;

@Entity
@Table(name = "policies")
public class Policy {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String customerName;
	private String productType;
	private double coverageAmount;
	private double premium;
	private String status = "ACTIVE";

	protected Policy() {
	}

	public Policy(String c, String t, double coverage, double premium) {
		this.customerName = c;
		this.productType = t;
		this.coverageAmount = coverage;
		this.premium = premium;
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

	public double getCoverageAmount() {
		return coverageAmount;
	}

	public double getPremium() {
		return premium;
	}

	public String getStatus() {
		return status;
	}

	public void update(String c, String t, double cov, double p, String s) {
		customerName = c;
		productType = t;
		coverageAmount = cov;
		premium = p;
		status = s;
	}
}