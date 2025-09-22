package com.parkinglot.models.slots;

import com.parkinglot.enums.SlotType;
import com.parkinglot.models.Gate;
import java.util.Map;

public class MediumSlot extends ParkingSlot {
    public MediumSlot(String slotId, double baseRate, Map<Gate, Integer> distances) {
        super(slotId, SlotType.MEDIUM, baseRate, distances);
    }
}