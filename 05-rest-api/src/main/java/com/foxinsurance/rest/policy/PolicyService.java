package com.foxinsurance.rest.policy;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import org.springframework.stereotype.Service;

@Service
public class PolicyService {
	private final Map<Long, Policy> data = new ConcurrentHashMap<>();
	private final AtomicLong ids = new AtomicLong();

	public PolicyService() {
		create("Ava Carter", "AUTO", 100000, 840);
		create("Mia Chen", "TRAVEL", 20000, 210);
	}

	public List<Policy> all() {
		return data.values().stream().sorted(Comparator.comparing(Policy::id)).toList();
	}

	public Optional<Policy> one(long id) {
		return Optional.ofNullable(data.get(id));
	}

	public Policy create(String c, String t, double cov, double p) {
		long id = ids.incrementAndGet();
		var x = new Policy(id, c, t, cov, p);
		data.put(id, x);
		return x;
	}

	public Optional<Policy> update(long id, String c, String t, double cov, double p) {
		if (!data.containsKey(id))
			return Optional.empty();
		var x = new Policy(id, c, t, cov, p);
		data.put(id, x);
		return Optional.of(x);
	}

	public boolean delete(long id) {
		return data.remove(id) != null;
	}
}
