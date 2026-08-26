package com.foxinsurance.liquibase.web;

import com.foxinsurance.liquibase.policy.*;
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
	public List<Policy> all() {
		return repo.findAll();
	}
}