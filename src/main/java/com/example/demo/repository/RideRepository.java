package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Ride;

import java.util.List;

/**
 * Repository interface for managing {@link Ride} entities.
 * Provides query methods for retrieving and deleting rides by driver ID.
 * 
 * @author Matej Mecar
 */
public interface RideRepository extends JpaRepository<Ride, Long> {

    /**
     * Retrieves all rides created by a specific driver.
     *
     * @param driverId identifier of the driver
     * @return list of rides associated with the given driver
     */
    List<Ride> findByDriverId(Long driverId);

    /**
     * Deletes all rides created by a specific driver.
     *
     * @param driverId identifier of the driver
     */
    void deleteByDriverId(Long driverId);
}
