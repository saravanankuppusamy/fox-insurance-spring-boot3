package com.foxinsurance.basics.web;

import com.foxinsurance.basics.product.*;
import java.util.List;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api")
public class ProductController {
	private final ProductService service;

	public ProductController(ProductService service) {
		this.service = service;
	}

	@GetMapping("/hello")
	public String hello(@RequestParam(defaultValue = "Student") String name) {
		return "Hello " + name + " from Fox Insurance!";
	}

	@GetMapping("/products")
	public List<InsuranceProduct> products() {
		return service.findAll();
	}
}
