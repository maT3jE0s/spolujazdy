package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.service.RideService;
import com.example.demo.model.Ride;

import java.util.List;

/**
 * REST controller responsible for handling ride-related operations.
 * Provides endpoints for creating, updating, searching and cancelling rides.
 * 
 * @author Matej Mecar
 */
@RestController
@RequestMapping("/api/rides")
@CrossOrigin(origins = "*")
public class RideController {

    private final RideService rideService;

    /**
     * Constructs a new {@code RideController} with the required service.
     *
     * @param rideService service handling ride logic
     */
    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    /**
     * Creates a new ride.
     *
     * @param ride ride data to be created
     * @return created ride wrapped in {@link ResponseEntity}
     */
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Ride ride) {
        return ResponseEntity.ok(rideService.save(ride));
    }

    /**
     * Searches for rides based on origin, destination and date.
     *
     * @param from origin city
     * @param to destination city
     * @param date departure date
     * @return list of matching rides
     */
    @GetMapping("/search")
    public List<Ride> search(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam String date
    ) {
        return rideService.getRides(0, Integer.MAX_VALUE, from, to, date);
    }

    /**
     * Retrieves a ride by its ID.
     *
     * @param id ride ID
     * @return ride wrapped in {@link ResponseEntity}
     */
    @GetMapping("/ride")
    public ResponseEntity<?> getRide(@RequestParam Long id) {
        Ride ride = rideService.findById(id);
        return ResponseEntity.ok(ride);
    }

    /**
     * Retrieves all rides created by a specific driver.
     *
     * @param id driver ID
     * @return list of rides wrapped in {@link ResponseEntity}
     */
    @GetMapping("/driver")
    public ResponseEntity<?> getDriverRides(@RequestParam Long id) {
        List<Ride> rides = rideService.getDriversRides(id);
        return ResponseEntity.ok(rides);
    }

    /**
     * Updates an existing ride.
     *
     * @param updatedRide ride data to update
     * @return updated ride wrapped in {@link ResponseEntity}
     */
    @PutMapping
    public ResponseEntity<?> updateRide(@RequestBody Ride updatedRide) {
        Ride ride = rideService.update(updatedRide);
        return ResponseEntity.ok(ride);
    }

    /**
     * Cancels a ride by its ID.
     *
     * @param ride ride containing the ID to cancel
     * @return cancellation result wrapped in {@link ResponseEntity}
     */
    @DeleteMapping
    public ResponseEntity<?> cancel(@RequestBody Ride ride) {
        boolean cancelled = rideService.cancel(ride.getId());

        if (!cancelled) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Cancelled");
    }

    /**
     * Retrieves all rides with optional filtering and pagination.
     *
     * @param page page number
     * @param size page size
     * @param from optional origin filter
     * @param to optional destination filter
     * @param date optional date filter
     * @return list of rides wrapped in {@link ResponseEntity}
     */
    @GetMapping("/all")
    public ResponseEntity<?> getAllRides(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to,
            @RequestParam(required = false) String date
    ) {
        return ResponseEntity.ok(
                rideService.getRides(page, size, from, to, date)
        );
    }
}
