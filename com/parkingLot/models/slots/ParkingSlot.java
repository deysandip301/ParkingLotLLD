package com.parkinglot.models.slots;

import com.parkinglot.enums.SlotType;
import com.parkinglot.models.Gate;
import java.util.Map;

public abstract class ParkingSlot {
    private final String slotId;
    private final SlotType slotType;
    private final double baseRate;
    private final Map<Gate, Integer> distances;
    private boolean isAvailable = true;

    public ParkingSlot(String slotId, SlotType slotType, double baseRate, Map<Gate, Integer> distances) {
        this.slotId = slotId;
        this.slotType = slotType;
        this.baseRate = baseRate;
        this.distances = distances;
    }

    public String getSlotId() {
        return slotId;
    }

    public SlotType getSlotType() {
        return slotType;
    }

    public double getBaseRate() {
        return baseRate;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public int getDistance(Gate gate) {
        return distances.getOrDefault(gate, Integer.MAX_VALUE);
    }

    public double getAdditionalCharges() {
        return 0.0; // Base implementation, decorators will add charges
    }
}