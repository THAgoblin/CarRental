
package com.Spring.carRental.service;

import com.Spring.carRental.model.Customer;
import com.Spring.carRental.repository.CustomerRepository;
import com.Spring.carRental.repository.RentalRepository;
import com.Spring.carRental.exception.CustomerNotFoundException;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final RentalRepository rentalRepository;

    public CustomerService( CustomerRepository customerRepository, RentalRepository rentalRepository) {

        this.customerRepository = customerRepository;
        this.rentalRepository = rentalRepository;
    }
//.findAll()
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
//.save(Cx Object)
    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }
//.findById(id)
    public Customer findCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException( "Customer with ID " + id + " not found!" ));
    }

    public void removeCustomer(Long id) { 
        Customer customer = findCustomer(id);

        //Warning : this is checking if a cx already has a Rental, he should pay what he owes us first
        if (rentalRepository.existsByCustomerId(id)) {
            throw new IllegalStateException(
                    "Cannot delete customer: existing rental records.");
        }
        customerRepository.delete(customer);
    }

    public Customer updateCustomer(Long id, Customer customer) {

        Customer existingCustomer = findCustomer(id);

        existingCustomer.setName(customer.getName());
        existingCustomer.setEmail(customer.getEmail());
        existingCustomer.setPNum(customer.getPNum());

        return customerRepository.save(existingCustomer);
    }
}
