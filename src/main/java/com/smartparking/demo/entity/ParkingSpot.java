package com.smartparking.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ParkingSpot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String spotNumber;

    @Enumerated(EnumType.STRING)
    private SpotType type;

    @Enumerated(EnumType.STRING)
    private SpotStatus status;
}