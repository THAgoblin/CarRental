package com.Spring.carRental.model;

import com.Spring.carRental.exception.VehicleNotAvailableException;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*; // New: imports JPA annotations for database mapping.
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

     @Setter
    @Getter
    @Entity // New: tells Spring/JPA that Vehicle is a database entity.
    @Inheritance(strategy = InheritanceType.JOINED) // New: Car and Motorcycle will have their own tables linked to Vehicle.
    public class Vehicle implements Comparable<Vehicle> {

        // Getters & Setters
        @Id // New: this field is the primary key in the database.
        @GeneratedValue(strategy = GenerationType.IDENTITY) // New: the database generates the ID automatically.
        @Setter(AccessLevel.NONE) // No setter for the automatically generated ID.
        private Long id; // Changed: no longer generate IDs manually.

        private String brand;
        private String model;
        private double dailyPrice;
        private boolean available;
        private String imageUrl;

        // New: Hibernate needs an empty constructor to create Vehicle objects from database records.
        protected Vehicle() {
        }

        // You need this constructor to make CRUD ops     .No need to assign the ID anymore.
        public Vehicle(String brand, String model, double dailyPrice, boolean available) {
            this.brand = brand;
            this.model = model;
            this.available = available;

            if (isPositivePrice(dailyPrice)) {
                this.dailyPrice = dailyPrice; //
            } else {
                System.out.println("Invalid daily price!");
            }
        }

        private boolean isPositivePrice(double dailyPrice) {
            return dailyPrice > 0;
        }

        @Override
        public String toString() {
            return "ID: " + id
                    + ", Brand: " + brand
                    + ", Model: " + model
                    + ", Price: " + dailyPrice + " MAD"
                    + ", Available: " + available;
        }

        //this → The current object.
        //instanceof Car → Checks if the current object is a Car object.
        //Returns "car" if the object is a Car , otherwise "motorcycle".
         // result in JSON : type:car or type:motorcycle
        @JsonProperty("type")
        public String getType() {
            return this instanceof Car ? "car" : "motorcycle";
        }

        //Not used, just to Train
        public void isAffordable(int budget) {
            if (dailyPrice > budget) {
                System.out.println("The " + brand + " is over your budget.");
            } else if (dailyPrice == budget) {
                System.out.println("The " + brand + " matches exactly your budget.");
            } else {
                System.out.println("The " + brand + " is within your budget.");
            }
        }
        //Not used, just to Train
        public void isAffAndAvailable(int budget) {
            if (available) {
                System.out.println(brand + (dailyPrice <= budget
                        ? " is available and affordable."
                        : " is available but over budget."));
            } else {
                System.out.println(brand + (dailyPrice <= budget
                        ? " is unavailable but affordable."
                        : " is unavailable and over budget."));
            }
        }
        //Not used, just to Train
        public void displayDetails() {
            System.out.println("===== Vehicle Details =====");
            System.out.println("ID: " + id);
            System.out.println("Brand: " + brand);
            System.out.println("Model: " + model);
            System.out.println("Daily Price: " + dailyPrice + " MAD");
            System.out.println("Available: " + (available ? "Yes" : "No"));
            System.out.println("===========================");
        }

        public double calculateRentalPrice(int days) {
            return days * dailyPrice;
        }
        //Not used, just to Train
        public double calculateRentalPrice(int days, int insurance) {
            return (days * dailyPrice) + insurance;
        }
        //Not used, just to Train
        public void calculateRentalPriceIfCarAvailable(int days) throws VehicleNotAvailableException {
            if (!available) {
                throw new VehicleNotAvailableException( "Vehicle is not available!");
            } else {
                System.out.println("For " + days + " days, The " + brand
                        + " is available now, and the price would be "
                        + calculateRentalPrice(days) + " MAD.");
            }
        }
        //Not used, just to Train
        public void checkAffordability(int budget) {
            int days = 1;

            System.out.println("The Budget is: " + budget);

            while (budget >= calculateRentalPrice(days)) {
                System.out.println("Day: " + days
                        + " and the Amount to pay is: " + calculateRentalPrice(days));
                days++;
            }

            System.out.println("Cost of all is: "
                    + calculateRentalPrice(days - 1));
        }
        //Not used, just to Train
        public void switchStmt(int options) {
            switch (options) {
                case 1: System.out.println("Annually"); break;
                case 2: System.out.println("Monthly"); break;
                case 4: System.out.println("Weekly"); break;
                default: System.out.println("Daily");
            }
        }

        //Default ASC Order
        @Override
        public int compareTo(Vehicle o) {
            return Double.compare(this.getDailyPrice(), o.getDailyPrice());
        }

    }
