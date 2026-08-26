package com.foxinsurance.app.policy;

import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PolicyService {
	private final PolicyRepository r;

	public PolicyService(PolicyRepository r) {
		this.r = r;
	}

	public List<Policy> all(String type) {
		return type == null ? r.findAll() : r.findByProductTypeIgnoreCase(type);
	}

	public Optional<Policy> one(long id) {
		return r.findById(id);
	}

	@Transactional
	public Policy create(String c, String t, double cov, double p) {
		return r.save(new Policy(c, t, cov, p));
	}

	@Transactional
	public Optional<Policy> update(long id, String c, String t, double cov, double p, String status) {
		return r.findById(id).map(x -> {
			x.update(c, t, cov, p, status);
			return x;
		});
	}

	public void delete(long id) {
		r.deleteById(id);
	}
}