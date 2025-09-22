package com.parkinglot.models.vehicles;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.enums.SlotType;

public class Car extends Vehicle {
    public Car(String licensePlate) {
        super(licensePlate, VehicleType.CAR);
    }

    @Override
    public SlotType getRequiredSlotType() {
        return SlotType.MEDIUM;
    }
}