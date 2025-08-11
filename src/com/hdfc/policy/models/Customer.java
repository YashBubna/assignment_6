package com.hdfc.policy.models;

import java.util.*;

public class Customer {
    private final String customerId;
    private String name;
    private int age;
    private Map<String, Policy> policies;

    public Customer(String customerId, String name, int age) {
        this.customerId = customerId;
        this.name = name;
        this.age = age;
        this.policies = new HashMap<>();
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Map<String, Policy> getPolicies() {
        return policies;
    }

    public void addPolicy(Policy policy) {
        policies.put(policy.getPolicyId(), policy);
    }

    public void removePolicy(String policyId) {
        policies.remove(policyId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        Customer customer = (Customer) o;
        return Objects.equals(customerId, customer.customerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customerId);
    }

    @Override
    public String toString() {
        return "Customer {ID=" + customerId + ", Name=" + name + ", Age=" + age + "}";
    }
}
