package com.foxinsurance.app.customer;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public List<Customer> all(String status) {
        if (status == null || status.isBlank()) return repository.findAll();
        return repository.findByStatusIgnoreCaseOrderByLastNameAscFirstNameAsc(status);
    }

    public Optional<Customer> one(long id) { return repository.findById(id); }

    public Customer create(String firstName, String lastName, String email, String phone) {
        return repository.save(new Customer(firstName, lastName, email, phone));
    }

    public Optional<Customer> update(long id, String firstName, String lastName, String email, String phone, String status) {
        return repository.findById(id).map(customer -> {
            customer.update(firstName, lastName, email, phone, status);
            return repository.save(customer);
        });
    }

    public void delete(long id) { repository.deleteById(id); }
}
