package com.parkinglot.models.slots;

import com.parkinglot.enums.SlotType;
import com.parkinglot.models.Gate;
import java.util.Map;

public class LargeSlot extends ParkingSlot {
    public LargeSlot(String slotId, double baseRate, Map<Gate, Integer> distances) {
        super(slotId, SlotType.LARGE, baseRate, distances);
    }
}