package com.smartparking.demo.config;

import com.smartparking.demo.entity.*;
import com.smartparking.demo.repository.ParkingSpotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final ParkingSpotRepository repo;

    @Override
    public void run(String... args) {

        if (repo.count() == 0) {

            // COMPACT
            for (int i = 1; i <= 8; i++) {
                ParkingSpot spot = new ParkingSpot();
                spot.setSpotNumber("C-" + i);
                spot.setType(SpotType.COMPACT);
                spot.setStatus(SpotStatus.AVAILABLE);
                repo.save(spot);
            }

            // EV
            for (int i = 1; i <= 3; i++) {
                ParkingSpot spot = new ParkingSpot();
                spot.setSpotNumber("EV-" + i);
                spot.setType(SpotType.EV);
                spot.setStatus(SpotStatus.AVAILABLE);
                repo.save(spot);
            }

            // BIKE
            for (int i = 1; i <= 4; i++) {
                ParkingSpot spot = new ParkingSpot();
                spot.setSpotNumber("B-" + i);
                spot.setType(SpotType.BIKE);
                spot.setStatus(SpotStatus.AVAILABLE);
                repo.save(spot);
            }

            // LARGE
            for (int i = 1; i <= 5; i++) {
                ParkingSpot spot = new ParkingSpot();
                spot.setSpotNumber("L-" + i);
                spot.setType(SpotType.LARGE);
                spot.setStatus(SpotStatus.AVAILABLE);
                repo.save(spot);
            }

            // REGULAR
            for (int i = 1; i <= 5; i++) {
                ParkingSpot spot = new ParkingSpot();
                spot.setSpotNumber("R-" + i);
                spot.setType(SpotType.REGULAR);
                spot.setStatus(SpotStatus.AVAILABLE);
                repo.save(spot);
            }
        }
    }
}