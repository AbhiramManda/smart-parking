package com.smartparking.demo.repository;

import com.smartparking.demo.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ParkingSpotRepository extends JpaRepository<ParkingSpot, Long> {

    Optional<ParkingSpot> findFirstByTypeAndStatus(
            SpotType type,
            SpotStatus status
    );
}