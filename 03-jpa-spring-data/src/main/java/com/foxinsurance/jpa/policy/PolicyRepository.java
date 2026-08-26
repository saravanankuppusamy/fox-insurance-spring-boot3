package com.foxinsurance.jpa.policy;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyRepository extends JpaRepository<Policy, Long> {
	List<Policy> findByProductTypeIgnoreCase(String productType);

	List<Policy> findByPremiumLessThan(double maxPremium);
}