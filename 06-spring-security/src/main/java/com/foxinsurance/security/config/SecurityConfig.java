package com.foxinsurance.security.config;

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
	SecurityFilterChain chain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(a -> a.requestMatchers("/public/**").permitAll().requestMatchers("/api/admin/**")
						.hasRole("ADMIN").requestMatchers("/api/**").hasAnyRole("USER", "ADMIN").anyRequest()
						.authenticated())
				.httpBasic(withDefaults()).formLogin(withDefaults()).logout(withDefaults());
		return http.build();
	}

	@Bean
	UserDetailsService users(PasswordEncoder e) {
		UserDetails u = User.withUsername("agent").password(e.encode("agent123")).roles("USER").build();
		UserDetails a = User.withUsername("admin").password(e.encode("admin123")).roles("USER", "ADMIN").build();
		return new InMemoryUserDetailsManager(u, a);
	}

	@Bean
	PasswordEncoder encoder() {
		return new BCryptPasswordEncoder();
	}
}
