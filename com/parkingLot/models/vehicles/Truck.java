package com.parkinglot.models.vehicles;

import com.parkinglot.enums.SlotType;
import com.parkinglot.enums.VehicleType;

public class Truck extends Vehicle {
    public Truck(String licensePlate) {
        super(licensePlate, VehicleType.TRUCK);
    }

    @Override
    public SlotType getRequiredSlotType() {
        return SlotType.LARGE;
    }
}