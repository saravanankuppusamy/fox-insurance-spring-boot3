package com.foxinsurance.jdbc.policy;

public record Policy(Long id, String customerName, String productType, double premium) {
}