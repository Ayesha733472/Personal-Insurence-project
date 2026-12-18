package com.insurance.policy.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.insurance.policy.entity.Policy;
import com.insurance.policy.repository.PolicyRepository;

@Service
public class PolicyService {

    private final PolicyRepository repository;

    public PolicyService(PolicyRepository repository) {
        this.repository = repository;
    }

    // Create Policy
    public Policy createPolicy(Policy policy) {

        if (repository.existsByPolicyNumber(
                policy.getPolicyNumber())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Policy number already exists");
        }

        if (!policy.getEndDate()
                .isAfter(policy.getStartDate())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "End date must be after start date");
        }

        policy.setId(null);

        return repository.save(policy);
    }

    // Get All Policies
    public List<Policy> getAllPolicies() {
        return repository.findAll();
    }

    // Get Policy By ID
    public Policy getPolicyById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Policy not found"));
    }

    // Get Policies By Customer ID
    public List<Policy> getPoliciesByCustomerId(
            Long customerId) {

        return repository.findByCustomerId(customerId);
    }

    // Update Policy
    public Policy updatePolicy(
            Long id, Policy details) {

        Policy policy = getPolicyById(id);

        if (!details.getEndDate()
                .isAfter(details.getStartDate())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "End date must be after start date");
        }

        if (!policy.getPolicyNumber()
                .equals(details.getPolicyNumber())
                && repository.existsByPolicyNumber(
                        details.getPolicyNumber())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Policy number already exists");
        }

        policy.setCustomerId(details.getCustomerId());
        policy.setPolicyNumber(details.getPolicyNumber());
        policy.setPolicyType(details.getPolicyType());
        policy.setPremiumAmount(details.getPremiumAmount());
        policy.setStartDate(details.getStartDate());
        policy.setEndDate(details.getEndDate());
        policy.setStatus(details.getStatus());

        return repository.save(policy);
    }

    // Delete Policy
    public void deletePolicy(Long id) {

        Policy policy = getPolicyById(id);

        repository.delete(policy);
    }
}