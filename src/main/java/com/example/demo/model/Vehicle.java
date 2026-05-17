package com.example.demo.model;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @Column(nullable = false, unique = true)
    private String ecv;

    private String model;
    @Column(name = "vehicle_year")
    private Integer year;
    private Integer seat;
    private String color;
    private Long ownerId;
}
