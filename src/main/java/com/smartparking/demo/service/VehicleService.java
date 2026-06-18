package com.smartparking.demo.service;

import com.smartparking.demo.dto.VehicleRequestDTO;
import com.smartparking.demo.dto.VehicleResponseDTO;
import com.smartparking.demo.entity.Vehicle;
import com.smartparking.demo.factory.VehicleFactory;
import com.smartparking.demo.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository repo;
    private final VehicleFactory factory;

    // CREATE VEHICLE
    public VehicleResponseDTO addVehicle(VehicleRequestDTO dto) {

        Vehicle vehicle = factory.create(
                dto.getNumberPlate(),
                dto.getOwnerName(),
                dto.getMake(),
                dto.getModel(),
                dto.getType()
        );

        Vehicle saved = repo.save(vehicle);

        return new VehicleResponseDTO(
                saved.getId(),
                saved.getNumberPlate(),
                saved.getOwnerName(),
                saved.getMake(),
                saved.getModel(),
                saved.getType()
        );
    }

    // GET ALL VEHICLES
    public List<VehicleResponseDTO> getAllVehicles() {

        return repo.findAll()
                .stream()
                .map(v -> new VehicleResponseDTO(
                        v.getId(),
                        v.getNumberPlate(),
                        v.getOwnerName(),
                        v.getMake(),
                        v.getModel(),
                        v.getType()
                ))
                .toList();
    }
}