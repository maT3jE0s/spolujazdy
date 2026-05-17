package com.example.demo;

import com.example.demo.model.Reservation;
import com.example.demo.model.Ride;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;

import org.springframework.http.*;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ReservationControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    /**
     * TC03.1 — Vytvorenie rezervácie
     */
    @Test
    void shouldCreateReservationSuccessfully() {
        Ride ride = Ride.builder()
                .fromCity("Bratislava")
                .toCity("Praha")
                .departureTime(LocalDateTime.of(2026, 5, 20, 10, 0))
                .price(20.0)
                .seats(3)
                .driverId(1L)
                .build();

        ResponseEntity<Ride> rideResponse = restTemplate.postForEntity(
                "/api/rides",
                ride,
                Ride.class
        );

        Ride createdRide = rideResponse.getBody();

        assertNotNull(createdRide);

        Reservation request = Reservation.builder()
                .rideId(createdRide.getId())
                .passengerId(2L)
                .build();

        ResponseEntity<Reservation> response = restTemplate.postForEntity(
                "/api/reservations",
                request,
                Reservation.class
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());

        Reservation reservation = response.getBody();

        assertNotNull(reservation);
        assertEquals(Reservation.Status.PENDING, reservation.getStatus());
    }

    /**
     * TC03.2 — Schválenie rezervácie
     */
    @Test
    void shouldApproveReservationAndDecreaseSeats() {
        Ride ride = Ride.builder()
                .fromCity("Bratislava")
                .toCity("Praha")
                .departureTime(LocalDateTime.of(2026, 5, 20, 10, 0))
                .price(20.0)
                .seats(3)
                .driverId(1L)
                .build();

        Ride createdRide = restTemplate.postForEntity(
                "/api/rides",
                ride,
                Ride.class
        ).getBody();

        assertNotNull(createdRide);

        Reservation reservationRequest = Reservation.builder()
                .rideId(createdRide.getId())
                .passengerId(2L)
                .build();

        Reservation reservation = restTemplate.postForEntity(
                "/api/reservations",
                reservationRequest,
                Reservation.class
        ).getBody();

        assertNotNull(reservation);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Reservation> entity =
                new HttpEntity<>(reservation, headers);

        ResponseEntity<Reservation> response = restTemplate.exchange(
                "/api/reservations/approve",
                HttpMethod.PUT,
                entity,
                Reservation.class
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());

        Reservation approvedReservation = response.getBody();

        assertNotNull(approvedReservation);

        assertEquals(
                Reservation.Status.APPROVED,
                approvedReservation.getStatus()
        );

        ResponseEntity<Ride> updatedRideResponse = restTemplate.getForEntity(
                "/api/rides/ride?id=" + createdRide.getId(),
                Ride.class
        );

        Ride updatedRide = updatedRideResponse.getBody();

        assertNotNull(updatedRide);

        assertEquals(2, updatedRide.getSeats());
    }

    /**
     * TC03.3 — Duplicitná rezervácia
     */
    @Test
    void shouldNotCreateDuplicateReservation() {
        Ride ride = Ride.builder()
                .fromCity("Bratislava")
                .toCity("Praha")
                .departureTime(LocalDateTime.of(2026, 5, 20, 10, 0))
                .price(20.0)
                .seats(3)
                .driverId(1L)
                .build();

        Ride createdRide = restTemplate.postForEntity(
                "/api/rides",
                ride,
                Ride.class
        ).getBody();

        assertNotNull(createdRide);

        Reservation request = Reservation.builder()
                .rideId(createdRide.getId())
                .passengerId(2L)
                .build();

        Reservation firstReservation = restTemplate.postForEntity(
                "/api/reservations",
                request,
                Reservation.class
        ).getBody();

        Reservation secondReservation = restTemplate.postForEntity(
                "/api/reservations",
                request,
                Reservation.class
        ).getBody();

        assertNotNull(firstReservation);
        assertNotNull(secondReservation);

        assertEquals(
                firstReservation.getId(),
                secondReservation.getId()
        );
    }

    /**
     * TC03.4 — Schválenie rezervácie pri 0 seats
     */
    @Test
    void shouldNotApproveReservationWhenNoSeatsAvailable() {
        Ride ride = Ride.builder()
                .fromCity("Bratislava")
                .toCity("Praha")
                .departureTime(LocalDateTime.of(2026, 5, 20, 10, 0))
                .price(20.0)
                .seats(0)
                .driverId(1L)
                .build();

        Ride createdRide = restTemplate.postForEntity(
                "/api/rides",
                ride,
                Ride.class
        ).getBody();

        assertNotNull(createdRide);

        Reservation request = Reservation.builder()
                .rideId(createdRide.getId())
                .passengerId(2L)
                .build();

        Reservation reservation = restTemplate.postForEntity(
                "/api/reservations",
                request,
                Reservation.class
        ).getBody();

        assertNotNull(reservation);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Reservation> entity =
                new HttpEntity<>(reservation, headers);

        ResponseEntity<Reservation> response = restTemplate.exchange(
                "/api/reservations/approve",
                HttpMethod.PUT,
                entity,
                Reservation.class
        );

        Reservation approvedReservation = response.getBody();

        assertNotNull(approvedReservation);

        assertNotEquals(
                Reservation.Status.APPROVED,
                approvedReservation.getStatus()
        );
    }
}