package com.parkinglot.decorators;

import com.parkinglot.models.slots.ParkingSlot;

public class CleaningServiceDecorator extends AddOnDecorator {
    private static final double CLEANING_RATE = 25.0; // Fixed cleaning service charge

    public CleaningServiceDecorator(ParkingSlot slot) {
        super(slot);
    }

    @Override
    protected double getServiceCharge() {
        return CLEANING_RATE;
    }

    @Override
    public String getServiceDescription() {
        return "Car Wash & Cleaning Service";
    }

    @Override
    public String getSlotId() {
        return decoratedSlot.getSlotId() + "-WASH";
    }
}