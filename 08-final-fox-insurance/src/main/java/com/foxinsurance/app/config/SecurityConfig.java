package com.foxinsurance.app.config;

import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.*;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	@Bean
	SecurityFilterChain chain(HttpSecurity h) throws Exception {
		h.csrf(c -> c.disable())
				.authorizeHttpRequests(a -> a.requestMatchers("/", "/index.html", "/css/**", "/h2-console/**")
						.permitAll().requestMatchers("/api/policies/**").hasAnyRole("AGENT", "ADMIN").anyRequest()
						.authenticated())
				.httpBasic(withDefaults());
		h.headers(x -> x.frameOptions(f -> f.sameOrigin()));
		return h.build();
	}

	@Bean
	UserDetailsService users(PasswordEncoder e) {
		return new InMemoryUserDetailsManager(
				User.withUsername("agent").password(e.encode("agent123")).roles("AGENT").build(),
				User.withUsername("admin").password(e.encode("admin123")).roles("AGENT", "ADMIN").build());
	}

	@Bean
	PasswordEncoder encoder() {
		return new BCryptPasswordEncoder();
	}
}