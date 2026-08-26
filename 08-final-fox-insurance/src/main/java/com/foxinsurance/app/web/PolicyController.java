package com.foxinsurance.app.web;

import com.foxinsurance.app.policy.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.net.URI;
import java.util.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {
	private final PolicyService s;

	public PolicyController(PolicyService s) {
		this.s = s;
	}

	@GetMapping
	public List<Policy> all(@RequestParam(required = false) String type) {
		return s.all(type);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Policy> one(@PathVariable long id) {
		return s.one(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<Policy> create(@Valid @RequestBody PolicyRequest r) {
		var x = s.create(r.customerName(), r.productType(), r.coverageAmount(), r.premium());
		return ResponseEntity.created(URI.create("/api/policies/" + x.getId())).body(x);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Policy> update(@PathVariable long id, @Valid @RequestBody PolicyRequest r) {
		return s.update(id, r.customerName(), r.productType(), r.coverageAmount(), r.premium(), r.status())
				.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable long id) {
		if (s.one(id).isEmpty())
			return ResponseEntity.notFound().build();
		s.delete(id);
		return ResponseEntity.noContent().build();
	}

	public record PolicyRequest(@NotBlank String customerName, @NotBlank String productType,
			@Positive double coverageAmount, @Positive double premium, @NotBlank String status) {
	}
}