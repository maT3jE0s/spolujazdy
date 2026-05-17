package com.example.demo.service;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

import com.example.demo.model.Ride;
import com.example.demo.repository.ReservationRepository;
import com.example.demo.repository.RideRepository;

import java.time.LocalDate;
import java.util.List;

/**
 * Service responsible for handling ride-related business logic.
 * Provides operations for creating, updating, retrieving and cancelling rides.
 * 
 * @author Matej Mecar
 */
@Service
public class RideService {

    private final RideRepository rideRepository;
    private final ReservationRepository reservationRepository;

    /**
     * Constructs a new {@code RideService} with required repositories.
     *
     * @param rideRepository repository for ride data
     * @param reservationRepository repository for reservation data
     */
    public RideService(RideRepository rideRepository, ReservationRepository reservationRepository) {
        this.rideRepository = rideRepository;
        this.reservationRepository = reservationRepository;
    }

    /**
     * Retrieves a ride by its ID.
     *
     * @param id ride ID
     * @return ride entity
     * @throws RuntimeException if ride is not found
     */
    public Ride findById(Long id) {
        return findRideOrThrow(id);
    }

    /**
     * Retrieves all rides created by a specific driver.
     *
     * @param id driver ID
     * @return list of rides
     */
    public List<Ride> getDriversRides(Long id) {
        return rideRepository.findByDriverId(id);
    }

    /**
     * Saves a new ride.
     *
     * @param ride ride to save
     * @return saved ride
     */
    public Ride save(Ride ride) {
        return rideRepository.save(ride);
    }

    /**
     * Updates an existing ride.
     *
     * @param updated updated ride data
     * @return updated ride
     * @throws RuntimeException if ride is not found
     */
    public Ride update(Ride updated) {
        Ride ride = findRideOrThrow(updated.getId());

        ride.setFromCity(updated.getFromCity());
        ride.setToCity(updated.getToCity());
        ride.setDepartureTime(updated.getDepartureTime());
        ride.setPrice(updated.getPrice());
        ride.setSeats(updated.getSeats());

        return rideRepository.save(ride);
    }

    /**
     * Cancels a ride and deletes all associated reservations.
     *
     * @param id ride ID
     * @return always {@code true}
     */
    @Transactional
    public boolean cancel(Long id) {
        reservationRepository.deleteByRideId(id);
        rideRepository.deleteById(id);
        return true;
    }

    /**
     * Retrieves rides with optional filtering and pagination.
     *
     * @param page page number
     * @param size page size
     * @param from optional origin filter
     * @param to optional destination filter
     * @param date optional date filter (ISO format)
     * @return filtered and paginated list of rides
     */
    public List<Ride> getRides(int page, int size, String from, String to, String date) {
        List<Ride> rides = rideRepository.findAll();
        rides = applyFilters(rides, from, to, date);
        return paginate(rides, page, size);
    }


    private Ride findRideOrThrow(Long id) {
        return rideRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ride not found"));
    }

    private List<Ride> applyFilters(List<Ride> rides, String from, String to, String date) {
        if (from != null && !from.isEmpty()) {
            rides = rides.stream()
                    .filter(r -> r.getFromCity().toLowerCase().startsWith(from.toLowerCase()))
                    .toList();
        }

        if (to != null && !to.isEmpty()) {
            rides = rides.stream()
                    .filter(r -> r.getToCity().toLowerCase().startsWith(to.toLowerCase()))
                    .toList();
        }

        if (date != null && !date.isEmpty()) {
            LocalDate filterDate = LocalDate.parse(date);

            rides = rides.stream()
                    .filter(r -> r.getDepartureTime().toLocalDate().equals(filterDate))
                    .toList();
        }

        return rides;
    }

    private List<Ride> paginate(List<Ride> rides, int page, int size) {
        int start = page * size;
        int end = Math.min(start + size, rides.size());

        if (start >= rides.size()) {
            return List.of();
        }

        return rides.subList(start, end);
    }
}
