package com.parkinglot.models.vehicles;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.enums.SlotType;

public class Bike extends Vehicle {
    public Bike(String licensePlate) {
        super(licensePlate, VehicleType.MOTORCYCLE);
    }

    @Override
    public SlotType getRequiredSlotType() {
        return SlotType.COMPACT;
    }
}