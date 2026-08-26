package com.foxinsurance.rest.config;

import org.springframework.context.annotation.*;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {
	@Bean
	RestClient foxRestClient(RestClient.Builder b) {
		return b.baseUrl("http://localhost:8085").build();
	}
}