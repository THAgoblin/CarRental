
package com.Spring.carRental.service;

// @Service: Marks this class as a Spring service.
// @Transactional: Ensures database operations succeed or roll back together.
// Constructor injection: Spring supplies the required repositories.

import com.Spring.carRental.exception.RentalNotFoundException;
import com.Spring.carRental.exception.VehicleNotAvailableException;
import com.Spring.carRental.exception.VehicleNotFoundException;
import com.Spring.carRental.exception.CustomerNotFoundException;

import com.Spring.carRental.model.Customer;
import com.Spring.carRental.model.Vehicle;
import com.Spring.carRental.model.Rental;
import com.Spring.carRental.model.RentalStatus;
import com.Spring.carRental.model.PaymentStatus;

import com.Spring.carRental.repository.CustomerRepository;
import com.Spring.carRental.repository.VehicleRepository;
import com.Spring.carRental.repository.RentalRepository;
import com.Spring.carRental.repository.PaymentRecordRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
 
@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;
    private final PaymentRecordRepository paymentRepository;

    public RentalService( RentalRepository rentalRepository, CustomerRepository customerRepository, VehicleRepository vehicleRepository, PaymentRecordRepository paymentRepository) {

        this.rentalRepository = rentalRepository;
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
        this.paymentRepository = paymentRepository;
    }

    // Returns all rentals.
    public List<Rental> getAllRentals() {
        return rentalRepository.findAll();
    }

    // Finds a rental by its ID.
    public Rental findRental(Long id) {
        return rentalRepository.findById(id)
                .orElseThrow(() -> new RentalNotFoundException("Rental not found!"));
    }

    // Creates a rental and makes the vehicle unavailable.
    @Transactional
    public Rental rentVehicle(Long customerId, Long vehicleId, int days) {

        Customer customer = customerRepository.findById(customerId) .orElseThrow(() -> new CustomerNotFoundException("Customer not found!"));

        Vehicle vehicle = vehicleRepository.findById(vehicleId) .orElseThrow(() -> new VehicleNotFoundException("Vehicle not found!"));

        // Conditions to pass before saving the rent
        if (days <= 0) {
            throw new IllegalArgumentException( "Days must be greater than zero!");
        }

        if (!vehicle.isAvailable()) {
            throw new VehicleNotAvailableException( "Vehicle is not available!");
        }

        vehicle.setAvailable(false); // Setting the vehicle as unavailable cause now it is rented so (unavailable)
        vehicleRepository.save(vehicle); // To save the vehicle to be false in the general vehicle column(can be removed ,no problem )

        Rental rental = new Rental(customer, vehicle, days);

        return rentalRepository.save(rental);
    }


    // Returns a vehicle only after successful payment.
    //rentalId is the id of the vehicle id associated with that ids rental
    @Transactional
    public void returnVehicle(Long rentalId) {
        //searching for a rental vehicle with :the id (rentalId) that exists with status active
        //Find it out to change it status to (Returned) , because it is now returned
        Rental ActiveRental = rentalRepository.findByVehicleIdAndStatus(rentalId,RentalStatus.ACTIVE)
                .orElseThrow(() -> new RentalNotFoundException("Active rental not found!"));

        // Find the "PAID rental" with the Active Rental id (Rented to return it)
        boolean paid = paymentRepository.existsByRentalIdAndStatus( ActiveRental.getId(), PaymentStatus.PAID );

        // if the  rental with the specified id is not paid ,throw error
        if (!paid) {
            throw new IllegalStateException ("Payment is required before returning the vehicle!");
        }

        // ActiveRental contains rental information:  Rental ID - Status - Vehicle reference (vehicle_id)
        // Find out a vehicle in Vehicle to change its availability to true (make it available)

        Vehicle vehicle = ActiveRental.getVehicle(); // since java starts from .getvehicle() upwards , that is why it goes from .getvehicle() to vehicle id through joinColumn then to rental service
        //Java Executes the getter of the vehicle field from the Rental object ,
        // then Hibernate finds the relation of @ManyToOne(name="vehicle_Id")  using the foreign key "vehicle_Id".
        // then gets the vehicle from Vehicle that has the same vehicle_id as ActiveRental.

        ActiveRental.setStatus(RentalStatus.RETURNED); // change the rental Status to "returned".
        vehicle.setAvailable(true); //Make the vehicle available again.

        rentalRepository.save(ActiveRental); // Save the rental with its updated status (RETURNED) in Rental
        vehicleRepository.save(vehicle); // Save the vehicle with its updated availability (true) in Vehicle

    }
}
