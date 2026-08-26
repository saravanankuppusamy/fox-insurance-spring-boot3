package com.foxinsurance.jpa.web;

import com.foxinsurance.jpa.policy.*;
import java.util.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {
	private final PolicyRepository repo;

	public PolicyController(PolicyRepository repo) {
		this.repo = repo;
	}

	@GetMapping
	public List<Policy> all(@RequestParam(required = false) String type) {
		return type == null ? repo.findAll() : repo.findByProductTypeIgnoreCase(type);
	}

	@GetMapping("/affordable")
	public List<Policy> affordable(@RequestParam(defaultValue = "1000") double max) {
		return repo.findByPremiumLessThan(max);
	}
}
