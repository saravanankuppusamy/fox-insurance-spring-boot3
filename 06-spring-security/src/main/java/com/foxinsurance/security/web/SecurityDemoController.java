package com.foxinsurance.security.web;

import java.security.Principal;
import java.util.Map;
import org.springframework.web.bind.annotation.*;

@RestController
public class SecurityDemoController {
	@GetMapping("/public/products")
	Map<String, Object> products() {
		return Map.of("products", new String[] { "AUTO", "HOME", "TRAVEL", "HEALTH" });
	}

	@GetMapping("/api/me")
	Map<String, String> me(Principal p) {
		return Map.of("authenticatedUser", p.getName());
	}

	@GetMapping("/api/admin/report")
	Map<String, String> report() {
		return Map.of("report", "Fox Insurance admin report");
	}
}