package com.parkinglot.models.slots;

import com.parkinglot.enums.SlotType;
import com.parkinglot.models.Gate;
import java.util.Map;

public class CompactSlot extends ParkingSlot {
    public CompactSlot(String slotId, double baseRate, Map<Gate, Integer> distances) {
        super(slotId, SlotType.COMPACT, baseRate, distances);
    }
}