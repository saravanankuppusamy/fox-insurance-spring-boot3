package com.foxinsurance.rest.web;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

@RestController
public class ClientDemoController {
	private final RestClient client;

	public ClientDemoController(RestClient c) {
		client = c;
	}

	@GetMapping("/api/client-demo")
	public String callSelf() {
		return client.get().uri("/api/policies").retrieve().body(String.class);
	}
}