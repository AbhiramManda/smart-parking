package com.smartparking.demo.factory;

import com.smartparking.demo.entity.Vehicle;
import com.smartparking.demo.entity.VehicleType;
import org.springframework.stereotype.Component;

@Component
public class VehicleFactory {

    public Vehicle create(String numberPlate,
                          String ownerName,
                          String make,
                          String model,
                          VehicleType type) {

        Vehicle v = new Vehicle();
        v.setNumberPlate(numberPlate);
        v.setOwnerName(ownerName);
        v.setMake(make);
        v.setModel(model);
        v.setType(type);

        return v;
    }
}