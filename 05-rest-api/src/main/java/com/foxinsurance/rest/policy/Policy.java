package com.foxinsurance.rest.policy;

public record Policy(Long id, String customerName, String productType, double coverage, double premium) {
}