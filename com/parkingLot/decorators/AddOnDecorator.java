package com.parkinglot.decorators;

import com.parkinglot.models.Gate;
import com.parkinglot.models.slots.ParkingSlot;
import java.util.Map;

public abstract class AddOnDecorator extends ParkingSlot {
    protected ParkingSlot decoratedSlot;

    public AddOnDecorator(ParkingSlot slot) {
        super(slot.getSlotId(), slot.getSlotType(), slot.getBaseRate(), getDistancesFromSlot(slot));
        this.decoratedSlot = slot;
        this.setAvailable(slot.isAvailable());
    }

    private static Map<Gate, Integer> getDistancesFromSlot(ParkingSlot slot) {
        return Map.of();
    }

    @Override
    public int getDistance(Gate gate) {
        return decoratedSlot.getDistance(gate);
    }

    @Override
    public double getAdditionalCharges() {
        return decoratedSlot.getAdditionalCharges() + getServiceCharge();
    }

    protected abstract double getServiceCharge();

    public abstract String getServiceDescription();
}