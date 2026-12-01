package com.Spring.carRental.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Objects;

@Service // Registers this class as a Spring service.
public class FileStorageService {

    // Defines the folder where vehicle images are stored.
    private final Path uploadPath = Paths.get("frontend/assets/images/vehicles");

    // Saves an uploaded image and returns its frontend URL.
    public String saveImage(MultipartFile file, String brand, String model) throws IOException {

        Files.createDirectories(uploadPath); // Creates the folder if it doesn't exist.

        // Combines brand and model, replacing invalid filename characters with "_".
        String vehicleName = (brand + "_" + model).replaceAll("[^a-zA-Z0-9_-]", "_");

        // Extracts the image file extension (e.g. .jpg or .png).
        // file.getOriginalFilename() may be null
        String extension = Objects.requireNonNull(file.getOriginalFilename()).substring(file.getOriginalFilename().lastIndexOf("."));

        // Creates a unique filename to avoid collisions.
        String fileName = java.util.UUID.randomUUID() + "_" + vehicleName + extension;

        // Builds the full path where the image will be saved.
        // uploadPath: frontend/assets/images/vehicles
        // resolve() combines a folder path with another path or filename.
        // fileName: abc123_BMW_X5.jpg
        Path filePath = uploadPath.resolve(fileName);

        // Copies the uploaded image into the folder.
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // Returns the URL used by the frontend to display the image.
        return "/assets/images/vehicles/" + fileName;
    }
}