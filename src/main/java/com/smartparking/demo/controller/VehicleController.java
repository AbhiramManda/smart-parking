package com.smartparking.demo.controller;

import com.smartparking.demo.dto.VehicleRequestDTO;
import com.smartparking.demo.dto.VehicleResponseDTO;
import com.smartparking.demo.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;

    @PostMapping
    public VehicleResponseDTO register(@RequestBody VehicleRequestDTO dto) {
        return vehicleService.addVehicle(dto);
    }

    @GetMapping
    public java.util.List<VehicleResponseDTO> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }
}