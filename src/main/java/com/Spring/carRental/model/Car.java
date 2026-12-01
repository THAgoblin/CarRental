    package com.Spring.carRental.model;

    import jakarta.persistence.Entity;
    import jakarta.persistence.PrimaryKeyJoinColumn;
    import lombok.Getter;
    import lombok.Setter;

    @Entity
    @PrimaryKeyJoinColumn(name = "vehicle_id")//2 tables share the same primary key
    @Getter
    @Setter
    public class Car extends Vehicle {

        private int numberOfDoors;

        protected Car() {
            super();
        }

        public Car(String   brand, String model, double dailyPrice, boolean available, int numberOfDoors) {
            super(brand, model, dailyPrice, available);
            this.numberOfDoors = numberOfDoors;
        }

        // already written in Vehicle
        @Override
        public double calculateRentalPrice(int days) {
            return days * getDailyPrice();
        }

        @Override
        public String toString() {
            return super.toString() + " | Doors: " + numberOfDoors;
        }
    }