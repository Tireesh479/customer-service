package com.verizon.customer.controller;

import com.verizon.customer.entity.Customer;
import com.verizon.customer.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/service1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService service;

    @GetMapping
    public List<Customer> getAllCustomers() {
        return service.getAllCustomers();
    }

    @GetMapping("/email/{email}")
    public Long getCustomerIdByEmail(@PathVariable String email) {
        Customer customer = service.getCustomerByEmail(email);
        if (customer != null) {
            return customer.getId();
        } else {
            throw new RuntimeException("Customer not found with email: " + email);
        }
    }


/*
    @GetMapping("/email/{email}")
    public Customer getCustomerByEmail(@PathVariable String email) {
        return service.getCustomerByEmail(email);
    }

 */

    @PostMapping
    public Customer saveCustomer(@RequestBody Customer customer) {
        return service.save(customer);
    }
}
