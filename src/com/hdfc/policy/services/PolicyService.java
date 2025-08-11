package com.hdfc.policy.services;

import com.hdfc.policy.models.*;
import com.hdfc.policy.repository.Repository;
import com.hdfc.policy.exceptions.*;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class PolicyService {

    private static volatile PolicyService instance;
    private Repository<Customer> customerRepository;

    private PolicyService() {
        customerRepository = new Repository<>();
    }

    public static PolicyService getInstance() {
        if (instance == null) {
            synchronized (PolicyService.class) {
                if (instance == null) {
                    instance = new PolicyService();
                }
            }
        }
        return instance;
    }

    public void addCustomer(Customer customer) {
        customerRepository.add(customer.getCustomerId(), customer);
    }

    public void removeCustomer(String customerId) {
        customerRepository.remove(customerId);
    }

    public void addPolicyToCustomer(String customerId, Policy policy) {
        Customer customer = customerRepository.getById(customerId);
        if (customer == null) throw new CustomerNotFoundException("Customer ID not found.");
        customer.addPolicy(policy);
    }

    public void removePolicyFromCustomer(String customerId, String policyId) {
        Customer customer = customerRepository.getById(customerId);
        if (customer == null) throw new CustomerNotFoundException("Customer ID not found.");
        customer.removePolicy(policyId);
    }

    public void printAllCustomersSortedByName() {
        TreeMap<String, Customer> sorted = new TreeMap<>();
        for (Customer c : customerRepository.getAll()) {
            sorted.put(c.getName(), c);
        }
        sorted.values().forEach(System.out::println);
    }

    public void printAllPoliciesSortedByPremium() {
        List<Policy> allPolicies = new ArrayList<>();
        for (Customer c : customerRepository.getAll()) {
            allPolicies.addAll(c.getPolicies().values());
        }

        allPolicies.sort(Comparator.comparingDouble(Policy::getPremiumAmount));
        allPolicies.forEach(System.out::println);
    }

    public double calculateTotalMaturityAmount(String customerId) {
        Customer customer = customerRepository.getById(customerId);
        if (customer == null) throw new CustomerNotFoundException("Customer not found.");
        return customer.getPolicies().values().stream()
                .mapToDouble(Policy::calculateMaturityAmount)
                .sum();
    }

    public Map<String, List<String>> exportCustomerData() {
        Map<String, List<String>> export = new HashMap<>();
        for (Customer c : customerRepository.getAll()) {
            List<String> policyIds = c.getPolicies().values().stream()
                    .map(Policy::getPolicyId)
                    .collect(Collectors.toList());
            export.put(c.getName(), policyIds);
        }
        return export;
    }

    // Iterators
    public void iteratePoliciesUsingKeySet() {
        customerRepository.getAll().forEach(customer -> {
            System.out.println("Customer: " + customer.getName());
            for (String key : customer.getPolicies().keySet()) {
                System.out.println("Policy ID: " + key);
            }
        });
    }

    public void iteratePoliciesUsingEntrySet() {
        customerRepository.getAll().forEach(customer -> {
            System.out.println("Customer: " + customer.getName());
            for (Map.Entry<String, Policy> entry : customer.getPolicies().entrySet()) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }
        });
    }

    public void iteratePoliciesUsingForEach() {
        customerRepository.getAll().forEach(customer -> {
            System.out.println("Customer: " + customer.getName());
            customer.getPolicies().forEach((id, policy) -> {
                System.out.println(id + " = " + policy);
            });
        });
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.getAll();
    }
}
