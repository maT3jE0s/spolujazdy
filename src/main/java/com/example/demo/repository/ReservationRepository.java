package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.Reservation;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for managing {@link Reservation} entities.
 * Provides query methods for retrieving reservations by ride, passenger,
 * and combined identifiers.
 * 
 * @author Matej Mecar
 */
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    /**
     * Retrieves all reservations associated with a specific ride.
     *
     * @param rideId identifier of the ride
     * @return list of reservations for the given ride
     */
    List<Reservation> findByRideId(Long rideId);

    /**
     * Retrieves all reservations created by a specific passenger.
     *
     * @param passengerId identifier of the passenger
     * @return list of reservations for the given passenger
     */
    List<Reservation> findByPassengerId(Long passengerId);

    /**
     * Retrieves a reservation for a specific ride and passenger combination.
     *
     * @param rideId identifier of the ride
     * @param passengerId identifier of the passenger
     * @return optional containing the reservation if found
     */
    Optional<Reservation> findByRideIdAndPassengerId(Long rideId, Long passengerId);

    /**
     * Deletes all reservations associated with a specific passenger.
     *
     * @param passengerId identifier of the passenger
     */
    @Transactional
    @Modifying
    void deleteByPassengerId(Long passengerId);

    /**
     * Deletes all reservations associated with a specific ride.
     *
     * @param rideId identifier of the ride
     */
    @Transactional
    @Modifying
    void deleteByRideId(Long rideId);
}
