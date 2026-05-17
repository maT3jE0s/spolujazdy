package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.model.Ride;
import com.example.demo.model.Reservation;
import com.example.demo.repository.RideRepository;
import com.example.demo.repository.ReservationRepository;

import java.util.Optional;
import java.util.List;

/**
 * Service responsible for handling reservation-related business logic.
 * Provides operations for creating, approving, rejecting and cancelling reservations.
 * 
 * @author Matej Mecar
 */
@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final RideRepository rideRepository;

    /**
     * Constructs a new {@code ReservationService} with required repositories.
     *
     * @param reservationRepository repository for reservation data
     * @param rideRepository repository for ride data
     */
    public ReservationService(ReservationRepository reservationRepository, RideRepository rideRepository) {
        this.reservationRepository = reservationRepository;
        this.rideRepository = rideRepository;
    }

    /**
     * Creates a reservation for a given ride and passenger.
     * If a reservation already exists, it is returned instead.
     *
     * @param rideId identifier of the ride
     * @param passengerId identifier of the passenger
     * @return created or existing reservation
     */
    public Reservation createReservation(Long rideId, Long passengerId) {
        return reservationRepository.findByRideIdAndPassengerId(rideId, passengerId)
                .orElseGet(() -> createNewReservation(rideId, passengerId));
    }

    private Reservation createNewReservation(Long rideId, Long passengerId) {
        Reservation reservation = Reservation.builder()
                .rideId(rideId)
                .passengerId(passengerId)
                .status(Reservation.Status.PENDING)
                .build();

        return reservationRepository.save(reservation);
    }

    /**
     * Approves a reservation and decreases available seats on the ride.
     *
     * @param id reservation ID
     * @return updated reservation
     */
    public Reservation approve(Long id) {
        Reservation reservation = findReservationOrThrow(id);
        reservation.setStatus(Reservation.Status.APPROVED);

        Ride ride = findRideOrThrow(reservation.getRideId());
        decreaseRideSeatsIfAvailable(ride);

        return reservationRepository.save(reservation);
    }

    private void decreaseRideSeatsIfAvailable(Ride ride) {
        if (ride.getSeats() > 0) {
            ride.setSeats(ride.getSeats() - 1);
            rideRepository.save(ride);
        }
    }

    /**
     * Rejects a reservation.
     *
     * @param id reservation ID
     * @return updated reservation
     */
    public Reservation reject(Long id) {
        Reservation reservation = findReservationOrThrow(id);
        reservation.setStatus(Reservation.Status.REJECTED);
        return reservationRepository.save(reservation);
    }

    /**
     * Cancels a reservation for a given ride and passenger.
     *
     * @param rideId ride ID
     * @param passengerId passenger ID
     * @return {@code true} if cancelled, {@code false} if not found
     */
    public boolean cancel(Long rideId, Long passengerId) {
        Optional<Reservation> reservation = reservationRepository.findByRideIdAndPassengerId(rideId, passengerId);

        if (reservation.isEmpty()) {
            return false;
        }

        reservationRepository.delete(reservation.get());
        return true;
    }

    /**
     * Deletes all reservations associated with a specific ride.
     *
     * @param id ride ID
     * @return always {@code true}
     */
    public boolean deleteAllRideReservations(Long id) {
        reservationRepository.deleteByRideId(id);
        return true;
    }

    /**
     * Retrieves all reservations for a specific passenger.
     *
     * @param passengerId passenger ID
     * @return list of reservations
     */
    public List<Reservation> getReservationsForPassenger(Long passengerId) {
        return reservationRepository.findByPassengerId(passengerId);
    }

    /**
     * Retrieves all reservations for a specific ride.
     *
     * @param rideId ride ID
     * @return list of reservations
     */
    public List<Reservation> getReservationsForRide(Long rideId) {
        return reservationRepository.findByRideId(rideId);
    }

    private Reservation findReservationOrThrow(Long id) {
        return reservationRepository.findById(id).orElseThrow();
    }

    private Ride findRideOrThrow(Long id) {
        return rideRepository.findById(id).orElseThrow();
    }
}
