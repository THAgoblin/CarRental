package com.Spring.carRental.dto;

import lombok.Getter;
import lombok.Setter;


//1. Request DTO – Data coming INTO your backend (customerId, vehicleId ,days),
//   specific ones that we need in his rentVechicle case
//



@Getter
@Setter
public class RentalRequest {

    // Getters
    private Long customerId;
    private Long vehicleId;
    private int days;

    public RentalRequest() {
    }

    public RentalRequest(Long customerId, Long vehicleId, int days) {
        this.customerId = customerId;
        this.vehicleId = vehicleId;
        this.days = days;
    }

}
//0- The names of the fields chosen matching the frontend JavaScript, where the JSON is created and sent through backend to be stored in the DB.

//1- Spring sees @RequestBody RentalRequest in your controller.

//2- Spring uses Jackson to create a RentalRequest object.

//3- Jackson matches the JSON property names to the DTO's fields using their names

//The connection is made through the field names from JS to S.Boot to DB through Repo.

//then to be used (in this case ) in a controller to narrow down the numbers of fields sent ,instead of the normal case which is  all the of rental fields.
