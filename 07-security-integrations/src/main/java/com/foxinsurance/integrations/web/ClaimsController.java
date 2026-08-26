package com.foxinsurance.integrations.web;

import java.util.*;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
public class ClaimsController {
	@GetMapping("/api/policies")
	Map<String, Object> policies(@AuthenticationPrincipal Jwt jwt) {
		return Map.of("subject", jwt.getSubject(), "scope", jwt.getClaimAsString("scope"), "policies",
				List.of("AUTO-1001", "HOME-2001"));
	}

	@GetMapping("/api/admin/audit")
	Map<String, String> audit() {
		return Map.of("status", "admin scope accepted");
	}
}