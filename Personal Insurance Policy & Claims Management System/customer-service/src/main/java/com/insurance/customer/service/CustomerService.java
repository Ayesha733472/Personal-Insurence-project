package com.insurance.customer.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.insurance.customer.entity.Customer;
import com.insurance.customer.repository.CustomerRepository;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    // Register customer
    public Customer registerCustomer(Customer customer) {

        return repository.save(customer);
    }

    // Get all customers
    public List<Customer> getAllCustomers() {

        return repository.findAll();
    }

    // Get customer by ID
    public Customer getCustomerById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Customer not found"));
    }

    // Update customer
    public Customer updateCustomer(Long id, Customer details) {

        Customer customer = getCustomerById(id);

        customer.setName(details.getName());
        customer.setEmail(details.getEmail());
        customer.setPhone(details.getPhone());
        customer.setAddress(details.getAddress());

        return repository.save(customer);
    }

    // Delete customer
    public void deleteCustomer(Long id) {

        Customer customer = getCustomerById(id);

        repository.delete(customer);
    }
}