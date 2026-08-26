package com.foxinsurance.jpa.config;

import com.foxinsurance.jpa.policy.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;

@Configuration
public class DataLoader {
	@Bean
	CommandLineRunner seed(PolicyRepository r) {
		return a -> {
			r.save(new Policy("Ava Carter", "AUTO", 840));
			r.save(new Policy("Noah Patel", "HOME", 1190));
			r.save(new Policy("Mia Chen", "TRAVEL", 210));
		};
	}
}
