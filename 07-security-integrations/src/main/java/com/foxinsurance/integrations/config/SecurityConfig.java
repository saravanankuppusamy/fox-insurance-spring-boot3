package com.foxinsurance.integrations.config;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.security.web.SecurityFilterChain;
import com.nimbusds.jose.jwk.source.ImmutableSecret;

@Configuration
public class SecurityConfig {
	@Value("${fox.jwt.secret}")
	String secret;

	@Bean
	SecretKey key() {
		return new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
	}

	@Bean
	JwtDecoder decoder(SecretKey k) {
		return NimbusJwtDecoder.withSecretKey(k).macAlgorithm(MacAlgorithm.HS256).build();
	}

	@Bean
	JwtEncoder encoder(SecretKey k) {
		return new NimbusJwtEncoder(new ImmutableSecret<>(k));
	}

	@Bean
	SecurityFilterChain chain(HttpSecurity h) throws Exception {
		h.csrf(c -> c.disable())
				.authorizeHttpRequests(a -> a.requestMatchers("/token", "/public/**").permitAll()
						.requestMatchers("/api/admin/**").hasAuthority("SCOPE_admin").requestMatchers("/api/**")
						.hasAuthority("SCOPE_policy.read").anyRequest().authenticated())
				.oauth2ResourceServer(o -> o.jwt(j -> {
				}));
		return h.build();
	}
}
