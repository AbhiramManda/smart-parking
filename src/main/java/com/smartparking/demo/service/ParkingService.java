package com.smartparking.demo.service;

import com.smartparking.demo.entity.*;
import com.smartparking.demo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ParkingService {

    private final ParkingSpotRepository spotRepo;
    private final VehicleRepository vehicleRepo;
    private final TicketRepository ticketRepo;

    /* =========================
       VEHICLE → SPOT MAPPING
    ========================= */
    public SpotType getRequiredSpotType(VehicleType type) {

        return switch (type) {
            case BIKE -> SpotType.BIKE;
            case EV -> SpotType.EV;
            case SUV, TRUCK -> SpotType.LARGE;
            case CAR, SEDAN, HATCHBACK, COUPE, CONVERTIBLE -> SpotType.COMPACT;
            default -> SpotType.REGULAR;
        };
    }

    /* =========================
       RESERVE SPOT (FIXED)
    ========================= */
    public Ticket reserveSpot(Long vehicleId) {

        Vehicle vehicle = vehicleRepo.findById(vehicleId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        SpotType requiredType = getRequiredSpotType(vehicle.getType());

        ParkingSpot spot = spotRepo
                .findFirstByTypeAndStatus(requiredType, SpotStatus.AVAILABLE)
                .orElseThrow(() -> new RuntimeException(
                        "No available spots for type: " + vehicle.getType()
                ));

        // lock spot immediately
        spot.setStatus(SpotStatus.RESERVED);
        spotRepo.save(spot);

        Ticket ticket = new Ticket();
        ticket.setVehicleId(vehicleId);
        ticket.setSpotId(spot.getId());
        ticket.setEntryTime(LocalDateTime.now());

        return ticketRepo.save(ticket);
    }

    /* =========================
       EXIT VEHICLE (FIXED)
    ========================= */
    public Ticket exit(Long ticketId) {

        Ticket ticket = ticketRepo.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        ParkingSpot spot = spotRepo.findById(ticket.getSpotId())
                .orElseThrow(() -> new RuntimeException("Spot not found"));

        ticket.setExitTime(LocalDateTime.now());

        spot.setStatus(SpotStatus.AVAILABLE);
        spotRepo.save(spot);

        return ticketRepo.save(ticket);
    }

    /* =========================
       GET ALL SPOTS
    ========================= */
    public List<ParkingSpot> getSpots() {
        return spotRepo.findAll();
    }

    /* =========================
       GROUPED SPOTS (FIXED)
    ========================= */
    public Map<SpotType, List<ParkingSpot>> getSpotsGrouped() {

        return spotRepo.findAll()
                .stream()
                .collect(Collectors.groupingBy(ParkingSpot::getType));
    }
}