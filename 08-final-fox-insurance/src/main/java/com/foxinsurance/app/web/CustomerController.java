package com.foxinsurance.app.web;

import com.foxinsurance.app.customer.Customer;
import com.foxinsurance.app.customer.CustomerService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Customer> all(@RequestParam(required = false) String status) {
        return service.all(status);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> one(@PathVariable long id) {
        return service.one(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Customer> create(@Valid @RequestBody CustomerRequest request) {
        Customer customer = service.create(request.firstName(), request.lastName(), request.email(), request.phone());
        return ResponseEntity.created(URI.create("/api/customers/" + customer.getId())).body(customer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable long id, @Valid @RequestBody CustomerRequest request) {
        return service.update(id, request.firstName(), request.lastName(), request.email(), request.phone(), request.status())
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        if (service.one(id).isEmpty()) return ResponseEntity.notFound().build();
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    public record CustomerRequest(
            @NotBlank String firstName,
            @NotBlank String lastName,
            @NotBlank @Email String email,
            String phone,
            @NotBlank String status) {}
}
