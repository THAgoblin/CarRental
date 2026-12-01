//The Rental record acts as a historical record of a rental transaction.
package com.Spring.carRental.model;


import jakarta.persistence.*; // JPA database annotations.
import lombok.Getter; // Automatically generates getters.
import lombok.Setter; // Automatically generates setters.
import lombok.AccessLevel;

@Entity // Stores Rental in a database table.
@Getter
@Setter
public class Rental {

    @Id // Primary key.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Database generates the ID.
    @Setter(AccessLevel.NONE) // No setter for the automatically generated ID.
    private Long id;

    @ManyToOne // Many rentals can belong to one customer.
    @JoinColumn(name = "customer_id") // Foreign key connecting Rental to Customer.
    private Customer customer;

    @ManyToOne // Many rentals can involve the same vehicle over time.
    @JoinColumn(name = "vehicle_id") // Foreign key connecting Rental to Vehicle.
    private Vehicle vehicle;

    private int days;

    private double totalPrice;

    // created status so Spring can use status in findByVehicleIdAndStatus() inside RentalRepository
    @Enumerated(EnumType.STRING)
    private RentalStatus status = RentalStatus.ACTIVE;


    // Empty constructor required by JPA.
    protected Rental() {
    }

    // Original constructor, without ID because the database generates it.
    public Rental(Customer customer, Vehicle vehicle, int days) {
        this.customer = customer;
        this.vehicle = vehicle;
        this.days = days;
        this.totalPrice = vehicle.calculateRentalPrice(days);
    }

    // toString
    @Override
    public String toString() {
        return "Rental ID: " + id +
                " | Customer: " + customer.getName() +
                " | Vehicle: " + vehicle +
                " | Days: " + days +
                " | Total Price: " + totalPrice;
    }
}
