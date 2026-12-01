
package com.Spring.carRental.controller;

// @RestController: Handles HTTP requests and returns JSON.
// @RequestMapping: Defines the base URL.
// @GetMapping: Retrieves rentals.
// @PostMapping: Creates a rental.
// @PutMapping: Updates a rental.
// @PathVariable: Reads a value from the URL.

// @RequestBody: Converts JSON into a Java object.
// @RequestBody: Takes JSON from frontend and Converts JSON into a Java object.


import com.Spring.carRental.model.Rental;
import com.Spring.carRental.dto.RentalRequest;
import com.Spring.carRental.service.RentalService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:63342")
@RestController
@RequestMapping("/rentals")
public class RentalController {

    private final RentalService rentalService;

    // Constructor injection.
    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    // Retrieves all rentals.
    @GetMapping
    public List<Rental> getAllRentals() {
        return rentalService.getAllRentals();
    }

    // Retrieves one rental by ID.
    @GetMapping("/{id}")
    public Rental findRental(@PathVariable Long id) {
        return rentalService.findRental(id);
    }

    // @RequestBody: Takes JSON from frontend and Converts JSON into a Java object.
    // Here we use RentalRequest to narrow down the fields we will need in the frontend  (just the ones we need cxId,vId,days)
    @PostMapping
    public Rental rentVehicle(@RequestBody RentalRequest request) {
        return rentalService.rentVehicle( request.getCustomerId(), request.getVehicleId(), request.getDays() );
    }

    // Returns a vehicle only after successful payment.
    @PutMapping("/return/{vehicleId}")
    public void returnVehicle(@PathVariable Long vehicleId) {
        rentalService.returnVehicle(vehicleId);
    }
}
