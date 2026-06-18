package com.smartparking.demo.command;

import com.smartparking.demo.entity.Ticket;
import com.smartparking.demo.service.ParkingService;

public class ParkVehicleCommand implements Command {

    private final ParkingService service;
    private final Long vehicleId;

    public ParkVehicleCommand(ParkingService service, Long vehicleId) {
        this.service = service;
        this.vehicleId = vehicleId;
    }

    @Override
    public void execute() {

        Ticket ticket = service.reserveSpot(vehicleId);

        System.out.println(
                "Vehicle parked successfully. Ticket ID: " + ticket.getId()
        );
    }
}