package com.example.demo;

import com.example.demo.model.Ride;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class RideControllerIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    /**
     * TC02.1 — Vytvorenie jazdy
     */
    @Test
    void shouldCreateRideSuccessfully() {

        Ride ride = Ride.builder()
                .fromCity("Bratislava")
                .toCity("Praha")
                .departureTime(LocalDateTime.of(2026, 5, 20, 10, 0))
                .price(20.0)
                .seats(3)
                .driverId(1L)
                .build();

        ResponseEntity<Ride> response = restTemplate.postForEntity(
                "/api/rides",
                ride,
                Ride.class
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());

        Ride createdRide = response.getBody();

        assertNotNull(createdRide);
        assertNotNull(createdRide.getId());

        assertEquals("Bratislava", createdRide.getFromCity());
        assertEquals("Praha", createdRide.getToCity());
    }

    /**
     * TC02.2 — Vyhľadanie jazdy
     */
    @Test
    void shouldFindRideSuccessfully() {

        Ride ride = Ride.builder()
                .fromCity("Bratislava")
                .toCity("Praha")
                .departureTime(LocalDateTime.of(2026, 5, 20, 10, 0))
                .price(20.0)
                .seats(3)
                .driverId(1L)
                .build();

        restTemplate.postForEntity(
                "/api/rides",
                ride,
                Ride.class
        );

        ResponseEntity<List<Ride>> response = restTemplate.exchange(
                "/api/rides/search?from=Bratislava&to=Praha&date=2026-05-20",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Ride>>() {}
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());

        List<Ride> rides = response.getBody();

        assertNotNull(rides);
        assertFalse(rides.isEmpty());

        Ride foundRide = rides.get(0);

        assertEquals("Bratislava", foundRide.getFromCity());
        assertEquals("Praha", foundRide.getToCity());
    }

    /**
     * TC02.3 — Vyhľadanie neexistujúcej jazdy
     */
    @Test
    void shouldReturnEmptyListWhenRideDoesNotExist() {

        ResponseEntity<List<Ride>> response = restTemplate.exchange(
                "/api/rides/search?from=Kosice&to=Berlin&date=2030-01-01",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Ride>>() {}
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());

        List<Ride> rides = response.getBody();

        assertNotNull(rides);
        assertTrue(rides.isEmpty());
    }

    /**
     * TC02.4 — Pagination
     */
    @Test
    void shouldReturnMaximumFiveRides() {

        for (int i = 0; i < 10; i++) {

            Ride ride = Ride.builder()
                    .fromCity("City" + i)
                    .toCity("Destination" + i)
                    .departureTime(LocalDateTime.of(2026, 5, 20, 10, 0))
                    .price(10.0)
                    .seats(3)
                    .driverId(1L)
                    .build();

            restTemplate.postForEntity(
                    "/api/rides",
                    ride,
                    Ride.class
            );
        }

        ResponseEntity<List<Ride>> response = restTemplate.exchange(
                "/api/rides/all?page=0&size=5",
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Ride>>() {}
        );

        assertEquals(HttpStatus.OK, response.getStatusCode());

        List<Ride> rides = response.getBody();

        assertNotNull(rides);
        assertTrue(rides.size() <= 5);
    }
}