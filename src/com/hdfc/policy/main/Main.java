package com.hdfc.policy.main;

import com.hdfc.policy.models.*;
import com.hdfc.policy.factory.PolicyFactory;
import com.hdfc.policy.services.PolicyService;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        PolicyService service = PolicyService.getInstance();

        Customer c1 = new Customer("C001", "Yash", 22);
        Customer c2 = new Customer("C002", "Amit", 50);
        Customer c3 = new Customer("C003", "Shweta", 46);
        service.addCustomer(c1);
        service.addCustomer(c2);
        service.addCustomer(c3);

        Policy p1 = PolicyFactory.createPolicy("LIFE", "P001", 10000, 10);
        Policy p2 = PolicyFactory.createPolicy("HEALTH", "P002", 8000, 5);
        Policy p3 = PolicyFactory.createPolicy("TERM", "P003", 6000, 7);
        Policy p4 = PolicyFactory.createPolicy("LIFE", "P004", 12000, 12);
        Policy p5 = PolicyFactory.createPolicy("HEALTH", "P005", 5000, 4);

        service.addPolicyToCustomer("C001", p1);
        service.addPolicyToCustomer("C001", p2);
        service.addPolicyToCustomer("C002", p3);
        service.addPolicyToCustomer("C002", p4);
        service.addPolicyToCustomer("C003", p5);

        System.out.println("\nAll Customers:");
        for (Customer c : service.getAllCustomers()) {
            System.out.println(c);
            c.getPolicies().values().forEach(System.out::println);
        }

        System.out.println("\nMaturity Amount for Alice: " + service.calculateTotalMaturityAmount("C001"));

        service.removePolicyFromCustomer("C001", "P002");

        service.removeCustomer("C003");

        System.out.println("\nCustomers Sorted by Name:");
        service.printAllCustomersSortedByName();

        System.out.println("\nAll Policies Sorted by Premium:");
        service.printAllPoliciesSortedByPremium();

        System.out.println("\nIterating Policies using keySet:");
        service.iteratePoliciesUsingKeySet();

        System.out.println("\nIterating Policies using entrySet:");
        service.iteratePoliciesUsingEntrySet();

        System.out.println("\nIterating Policies using forEach:");
        service.iteratePoliciesUsingForEach();

        System.out.println("\nExported Customer Data:");
        Map<String, List<String>> export = service.exportCustomerData();
        export.forEach((name, policyList) -> {
            System.out.println(name + ": " + policyList);
        });
    }
}
