package com.foxinsurance.jdbc.web;

import com.foxinsurance.jdbc.policy.*;
import java.util.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {
	private final PolicyDao dao;

	public PolicyController(PolicyDao dao) {
		this.dao = dao;
	}

	@GetMapping
	public List<Policy> all() {
		return dao.findAll();
	}

	@PostMapping
	public void add(@RequestBody CreatePolicy r) {
		dao.create(r.customerName(), r.productType(), r.premium());
	}

	public record CreatePolicy(String customerName, String productType, double premium) {
	}
}
