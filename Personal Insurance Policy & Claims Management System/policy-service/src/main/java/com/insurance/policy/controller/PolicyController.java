package com.insurance.policy.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.insurance.policy.entity.Policy;
import com.insurance.policy.service.PolicyService;

@RestController
@RequestMapping("/api/policies")
public class PolicyController {

    private final PolicyService service;

    public PolicyController(PolicyService service) {
        this.service = service;
    }

    // Create Policy
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Policy createPolicy(
            @Valid @RequestBody Policy policy) {

        return service.createPolicy(policy);
    }

    // Get All Policies
    @GetMapping
    public List<Policy> getAllPolicies() {

        return service.getAllPolicies();
    }

    // Get Policy By ID
    @GetMapping("/{id}")
    public Policy getPolicyById(
            @PathVariable Long id) {

        return service.getPolicyById(id);
    }

    // Get Policies By Customer ID
    @GetMapping("/customer/{customerId}")
    public List<Policy> getPoliciesByCustomerId(
            @PathVariable Long customerId) {

        return service.getPoliciesByCustomerId(customerId);
    }

    // Update Policy
    @PutMapping("/{id}")
    public Policy updatePolicy(
            @PathVariable Long id,
            @Valid @RequestBody Policy policy) {

        return service.updatePolicy(id, policy);
    }

    // Delete Policy
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePolicy(
            @PathVariable Long id) {

        service.deletePolicy(id);
    }
}