package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Reservation;
import com.example.demo.service.ReservationService;

/**
 * REST controller responsible for handling reservation-related operations.
 * Provides endpoints for creating, approving, rejecting and cancelling reservations.
 * 
 * @author Matej Mecar
 */
@RestController
@RequestMapping("/api/reservations")
@CrossOrigin(origins = "*")
public class ReservationController {

    private final ReservationService reservationService;

    /**
     * Constructs a new {@code ReservationController} with the required service.
     *
     * @param reservationService service handling reservation logic
     */
    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    /**
     * Creates a new reservation for a given ride and passenger.
     *
     * @param req reservation request containing ride and passenger IDs
     * @return created reservation wrapped in {@link ResponseEntity}
     */
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Reservation req) {
        Reservation reservation = reservationService.createReservation(
                req.getRideId(),
                req.getPassengerId()
        );

        return ResponseEntity.ok(reservation);
    }

    /**
     * Approves a reservation.
     *
     * @param req reservation containing the ID to approve
     * @return updated reservation wrapped in {@link ResponseEntity}
     */
    @PutMapping("/approve")
    public ResponseEntity<?> approve(@RequestBody Reservation req) {
        return ResponseEntity.ok(reservationService.approve(req.getId()));
    }

    /**
     * Rejects a reservation.
     *
     * @param req reservation containing the ID to reject
     * @return updated reservation wrapped in {@link ResponseEntity}
     */
    @PutMapping("/reject")
    public ResponseEntity<?> reject(@RequestBody Reservation req) {
        return ResponseEntity.ok(reservationService.reject(req.getId()));
    }

    /**
     * Retrieves all reservations for a specific passenger.
     *
     * @param id passenger ID
     * @return list of reservations wrapped in {@link ResponseEntity}
     */
    @GetMapping("/passenger")
    public ResponseEntity<?> getPassengerReservations(@RequestParam Long id) {
        return ResponseEntity.ok(reservationService.getReservationsForPassenger(id));
    }

    /**
     * Retrieves all reservations for a specific ride.
     *
     * @param id ride ID
     * @return list of reservations wrapped in {@link ResponseEntity}
     */
    @GetMapping("/ride")
    public ResponseEntity<?> getReservationsForRide(@RequestParam Long id) {
        return ResponseEntity.ok(reservationService.getReservationsForRide(id));
    }

    /**
     * Cancels a reservation for a given ride and passenger.
     *
     * @param req reservation request containing ride and passenger IDs
     * @return cancellation result wrapped in {@link ResponseEntity}
     */
    @DeleteMapping
    public ResponseEntity<?> cancel(@RequestBody Reservation req) {
        boolean cancelled = reservationService.cancel(req.getRideId(), req.getPassengerId());

        if (!cancelled) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Cancelled");
    }
}
