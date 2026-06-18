package com.smartparking.demo.dto;

import com.smartparking.demo.entity.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class VehicleResponseDTO {

    private Long id;
    private String numberPlate;
    private String ownerName;
    private String make;
    private String model;
    private VehicleType type;
}