package com.parkinglot.decorators;

import com.parkinglot.models.slots.ParkingSlot;

public class ChargingSlotDecorator extends AddOnDecorator {
    private static final double CHARGING_RATE = 15.0; // Additional hourly rate for EV charging

    public ChargingSlotDecorator(ParkingSlot slot) {
        super(slot);
    }

    @Override
    protected double getServiceCharge() {
        return CHARGING_RATE;
    }

    @Override
    public String getServiceDescription() {
        return "EV Charging Station";
    }

    @Override
    public String getSlotId() {
        return decoratedSlot.getSlotId() + "-EV";
    }
}