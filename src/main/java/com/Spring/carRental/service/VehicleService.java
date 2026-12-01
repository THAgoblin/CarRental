
package com.Spring.carRental.service;

import com.Spring.carRental.model.Vehicle;
import com.Spring.carRental.repository.VehicleRepository;
import com.Spring.carRental.exception.VehicleNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final FileStorageService fileStorageService;

    public VehicleService(
            VehicleRepository vehicleRepository, FileStorageService fileStorageService) {
        this.vehicleRepository = vehicleRepository;
        this.fileStorageService = fileStorageService;
    }

    // Add vehicle with image
    public Vehicle addVehicle(Vehicle vehicle, MultipartFile image) throws IOException {


        String imageUrl = fileStorageService.saveImage( image, vehicle.getBrand(), vehicle.getModel());
        vehicle.setImageUrl(imageUrl);// we could write it inside Vehicle ->
        // but Vehicle should store vehicle information (brand, model, price, availability, image URL). It shouldn't handle file operations.

        return vehicleRepository.save(vehicle); //this is the only line that is usually written cause with it the model fields gets saved after inserting the values into the fields in the frontend
    }

    // Get all vehicles
    public List<Vehicle> getVehicles() {
        return vehicleRepository.findAll();
    }

    // Find vehicle by ID (To work on with it)
    public Vehicle findById(Long id) {
        return vehicleRepository.findById(id) .orElseThrow(() -> new VehicleNotFoundException( "Vehicle ID " + id + " not found!" ));
    }

    // Remove vehicle (To work on)
    public void removeById(Long id) {
        Vehicle vehicle = findById(id);
        vehicleRepository.delete(vehicle);
    }


    // Update daily price (To work on)
    public void updateDailyPrice(Long id, double dailyPrice) {
        Vehicle vehicle = findById(id);
        vehicle.setDailyPrice(dailyPrice);
        vehicleRepository.save(vehicle);
    }
}
