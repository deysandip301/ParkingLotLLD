package com.parkinglot.strategies.assignment;

import com.parkinglot.models.Gate;
import com.parkinglot.models.slots.ParkingSlot;
import java.util.Comparator;

public class SlotDistanceComparator implements Comparator<ParkingSlot> {
    private final Gate gate;

    public SlotDistanceComparator(Gate gate) {
        this.gate = gate;
    }

    @Override
    public int compare(ParkingSlot s1, ParkingSlot s2) {
        int distanceCompare = Integer.compare(s1.getDistance(gate), s2.getDistance(gate));
        if (distanceCompare != 0) {
            return distanceCompare;
        }
        return s1.getSlotId().compareTo(s2.getSlotId());
    }
}