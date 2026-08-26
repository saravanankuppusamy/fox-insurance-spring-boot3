package com.foxinsurance.rest.web;

import com.foxinsurance.rest.policy.*;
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
	public List<Policy> all() {
		return s.all();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Policy> one(@PathVariable long id) {
		return s.one(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<Policy> create(@Valid @RequestBody Request r) {
		var p = s.create(r.customerName(), r.productType(), r.coverage(), r.premium());
		return ResponseEntity.created(URI.create("/api/policies/" + p.id())).body(p);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Policy> update(@PathVariable long id, @Valid @RequestBody Request r) {
		return s.update(id, r.customerName(), r.productType(), r.coverage(), r.premium()).map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable long id) {
		return s.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
	}

	public record Request(@NotBlank String customerName, @NotBlank String productType, @Positive double coverage,
			@Positive double premium) {
	}
}
