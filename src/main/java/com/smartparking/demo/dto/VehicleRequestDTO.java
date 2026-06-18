package com.smartparking.demo.dto;

import com.smartparking.demo.entity.VehicleType;
import lombok.Data;

@Data
public class VehicleRequestDTO {

    private String numberPlate;
    private String ownerName;
    private String make;
    private String model;
    private VehicleType type;
}