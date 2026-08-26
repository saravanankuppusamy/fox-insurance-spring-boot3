package com.foxinsurance.integrations.web;

import java.time.*;
import java.util.Map;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.web.bind.annotation.*;

@RestController
public class TokenController {
	private final JwtEncoder enc;

	public TokenController(JwtEncoder e) {
		enc = e;
	}

	@PostMapping("/token")
	public Map<String, String> token(@RequestParam(defaultValue = "student") String subject,
			@RequestParam(defaultValue = "policy.read") String scope) {
		Instant now = Instant.now();
		JwtClaimsSet c = JwtClaimsSet.builder().issuer("fox-insurance-training").issuedAt(now)
				.expiresAt(now.plusSeconds(3600)).subject(subject).claim("scope", scope).build();
		JwsHeader h = JwsHeader.with(() -> "HS256").build();
		return Map.of("access_token", enc.encode(JwtEncoderParameters.from(h, c)).getTokenValue(), "token_type",
				"Bearer", "scope", scope);
	}

	@GetMapping("/public/integration-notes")
	Map<String, String> notes() {
		return Map.of("LDAP", "directory authentication", "SAML", "enterprise browser SSO", "OAuth2",
				"delegated authorization", "JWT", "token format often used with OAuth2/OIDC");
	}
}