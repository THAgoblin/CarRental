
package com.Spring.carRental.model;

import jakarta.persistence.Entity; // Maps Motorcycle to its own database table.
import jakarta.persistence.PrimaryKeyJoinColumn; // Connects Motorcycle's table to Vehicle's table.
import lombok.Getter; // Automatically generates getters.
import lombok.Setter;

@Entity
@PrimaryKeyJoinColumn(name = "vehicle_id") // Foreign key referencing Vehicle's ID.
@Getter
@Setter
public class Motorcycle extends Vehicle {

    private int engineCapacity;

    // Empty constructor required by JPA.
    public Motorcycle() {
        super();
    }

    // Original constructor.
    public Motorcycle(String brand, String model, double dailyPrice, boolean available, int engineCapacity) {

        super(brand, model, dailyPrice, available);
        this.engineCapacity = engineCapacity;
    }

    @Override
    public String toString() {
        return "Id:" + super.getId()
                + " | Brand:" + super.getBrand()
                + " | Model:" + super.getModel()
                + " | DailyPrice:" + super.getDailyPrice()
                + " | Available:" + super.isAvailable()
                + " | Engine Capacity:" + getEngineCapacity();
    }

    @Override
    public double calculateRentalPrice(int days) {
        return (days * getDailyPrice()) * 90 / 100;
    }
}
