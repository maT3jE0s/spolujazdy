package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Vehicle;
import com.example.demo.service.VehicleService;

import java.util.List;

@RestController
@RequestMapping("/api/vehicle")
@CrossOrigin(origins = "*")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping("/create")
    public Vehicle createVehicle(@RequestBody Vehicle vehicle) {
        return vehicleService.createVehicle(vehicle);
    }

    @GetMapping("/owner/{ownerId}")
    public List<Vehicle> getVehicles(@PathVariable Long ownerId) {
        return vehicleService.getVehiclesByOwner(ownerId);
    }
}
