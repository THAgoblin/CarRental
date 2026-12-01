
package com.Spring.carRental.controller;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.Spring.carRental.model.Customer;
import com.Spring.carRental.service.CustomerService;

import org.springframework.web.bind.annotation.*;
import java.util.List;
@CrossOrigin(origins = "http://localhost:63342")
@RestController // Handles REST API requests.
@RequestMapping("/customers") // Base URL for customer endpoints.
public class CustomerController {

    private final CustomerService customerService;

    // Spring automatically injects CustomerService.
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // GET: Retrieve all customers.
    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    // GET: Retrieve one customer by ID.
    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Long id) {
        return customerService.findCustomer(id);
    }

    // POST: Add a customer.
    // @RequestBody: Takes JSON from frontend and Converts JSON into a Java object.
    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer) {
        return customerService.addCustomer(customer);
    }

    // PUT: Update a customer.
    // @RequestBody: Takes JSON from frontend and Converts JSON into a Java object.
    @PutMapping("/{id}")
    public Customer updateCustomer( @PathVariable Long id, @RequestBody Customer customer) {
         return customerService.updateCustomer(id, customer);
    }

    // DELETE: Remove a customer.
    // WARNING : SINCE  delete does not return any value (because it just deletes ), we do not use return . we use void
    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable Long id) {
        customerService.removeCustomer(id);
    }

}
