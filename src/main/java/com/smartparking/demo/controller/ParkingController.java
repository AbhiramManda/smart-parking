package com.smartparking.demo.controller;

import com.smartparking.demo.entity.*;
import com.smartparking.demo.service.ParkingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/parking")
@RequiredArgsConstructor
public class ParkingController {

    private final ParkingService service;

    /* =========================
       GET ALL SPOTS
    ========================= */
    @GetMapping("/spots")
    public List<ParkingSpot> getSpots() {
        return service.getSpots();
    }

    /* =========================
       GROUPED SPOTS (NEW)
    ========================= */
    @GetMapping("/spots/grouped")
    public Map<SpotType, List<ParkingSpot>> getGroupedSpots() {
        return service.getSpotsGrouped();
    }

    /* =========================
       RESERVE SPOT
    ========================= */
    @PostMapping("/reserve")
    public Ticket reserve(@RequestParam Long vehicleId) {
        return service.reserveSpot(vehicleId);
    }

    /* =========================
       EXIT
    ========================= */
    @PostMapping("/exit/{ticketId}")
    public Ticket exit(@PathVariable Long ticketId) {
        return service.exit(ticketId);
    }
}