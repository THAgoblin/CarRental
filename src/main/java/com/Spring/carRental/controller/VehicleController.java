
package com.Spring.carRental.controller;

import com.Spring.carRental.repository.CarRepository;
import com.Spring.carRental.repository.MotorcycleRepository;
import com.Spring.carRental.model.Car;
import com.Spring.carRental.model.Motorcycle;
import com.Spring.carRental.model.Vehicle;
import com.Spring.carRental.dto.VehicleResponse;
import com.Spring.carRental.service.VehicleService;

import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:63342")
@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;
    private final CarRepository carRepository;
    private final MotorcycleRepository motorcycleRepository;

    // Injects the service and repositories needed by this controller.
    public VehicleController(VehicleService vehicleService, CarRepository carRepository, MotorcycleRepository motorcycleRepository) {
        this.vehicleService = vehicleService;
        this.carRepository = carRepository;
        this.motorcycleRepository = motorcycleRepository;
    }

    // GET /vehicles - Retrieves all vehicles and converts them into response DTOs.
    @GetMapping
    public List<VehicleResponse> getAllVehicles() {
        return vehicleService.getVehicles().stream()
                .map(vehicle -> new VehicleResponse(
                        vehicle.getId(),
                        vehicle.getBrand(),
                        vehicle.getModel(),
                        vehicle.getDailyPrice(),
                        vehicle.isAvailable(),
                        vehicle instanceof Car ? "car" : "motorcycle",
                        vehicle.getImageUrl()
                ))
                .toList();
    }

    // GET /vehicles/cars - Retrieves all cars from the database.
    @GetMapping("/cars")
    public List<Car> getCars() { return carRepository.findAll(); }

    // GET /vehicles/motorcycles - Retrieves all motorcycles from the database.
    @GetMapping("/motorcycles")
    public List<Motorcycle> getMotorcycles() { return motorcycleRepository.findAll(); }


    //STEPS OF CREATING A VEHICLE CONTROLLER :

    //1) addVehicle() receives the frontend request (Your frontend JavaScript sends the JSON to your Spring Boot backend.).

    //2) Converts the JSON into a Map Using Jackson's ObjectMapper:
    //- Map<String, Object> data = new ObjectMapper().readValue(jsonData, Map.class);
    //
    //- jsonData: JSON String received from the frontend.
    //- ObjectMapper: The Jackson tool (class) responsible for JSON conversion.    //- readValue(): A method inside ObjectMapper that reads JSON and converts it into a Java object.    //- Map.class: Tells Jackson to create a Map.

    //3) Calls createVehicle(data). using  Vehicle vehicle = createVehicle(data); inside the @PostMapping

    //4) createVehicle() creates the Car or Motorcycle.

    //5) Execution returns to addVehicle(), which calls the service.


    //This method accepts requests whose content type is multipart/form-data.
        @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
        // We use @RequestPart because we're sending JSON and an image together in one multipart request.
        public Vehicle addVehicle( @RequestPart("data") String jsonData, @RequestPart("image") MultipartFile image) throws IOException {

            // Converts JSON string into a Map.
            Map<String, Object> data = new ObjectMapper().readValue(jsonData, Map.class);

            // puts the data inside createVehicle inside a field with Vehicle Type
            Vehicle vehicle = createVehicle(data);

            // Sends the vehicle and image to the service to handle saving them.
            return vehicleService.addVehicle(vehicle, image);
        }

    // Receives the vehicle information as key-value pairs Map<String, Object> named data
    // { "type": "car",
    //  "brand": "BMW",....}
    private Vehicle createVehicle(Map<String,Object> data) {

        // We use data.get() from Map ,
        String type = (String) data.get("type");
        String brand = (String) data.get("brand");
        String model = (String) data.get("model");
        double price = ((Number) data.get("dailyPrice")).doubleValue();
        boolean available = (Boolean) data.get("available");

        // Creates a Car and adds its specific numberOfDoors field.
        // We return the Object here

        if ("car".equalsIgnoreCase(type)) {
            return new Car( brand, model, price, available, ((Number) data.get("numberOfDoors")).intValue()
            );
        }

        // Creates a Motorcycle and adds its specific engineCapacity field.
        // We return the Object here
        if ("motorcycle".equalsIgnoreCase(type)) {
            return new Motorcycle( brand, model, price, available, ((Number) data.get("engineCapacity")).intValue()
            );
        }

        // Stops the operation if the supplied vehicle type is unsupported.
        throw new IllegalArgumentException("Invalid vehicle type!");
    }
}

    //Why do we need to convert JSON into another Data-Structure ?:
    //Because JSON is not a Java data structure. It's a text format
    //JSON can be converted into:
    //- Map – key-value pairs.
    //- Custom Java class – such as Vehicle.
    //- List – a collection of objects.
    //- Array – a fixed-size collection.