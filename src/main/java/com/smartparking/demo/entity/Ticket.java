package com.smartparking.demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long vehicleId;
    private Long spotId;

    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    private Double fee;
}