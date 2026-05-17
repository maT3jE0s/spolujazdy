package com.example.demo.model;

import java.time.LocalDateTime;

import jakarta.persistence.*;

import lombok.*;

/**
 * Represents a ride offered by a driver.
 * Contains information about route, departure time, pricing and seat availability.
 * 
 * @author Matej Mecar
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "rides")
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vehicleEcv;
    private String fromCity;
    private String toCity;
    private LocalDateTime departureTime;
    private Double price;
    private Integer seats;
    private Long driverId;
}
