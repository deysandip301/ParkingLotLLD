package com.parkinglot.strategies.assignment;

import com.parkinglot.ParkingLot;
import com.parkinglot.enums.SlotType;
import com.parkinglot.models.Gate;
import com.parkinglot.models.slots.ParkingSlot;
import com.parkinglot.models.vehicles.Vehicle;

public class NearestSlotWithFallbackStrategy implements ParkingAssignmentStrategy {
    @Override
    public ParkingSlot findSlot(ParkingLot parkingLot, Vehicle vehicle, Gate entryGate) {
        SlotType idealType = vehicle.getRequiredSlotType();
        ParkingSlot slot = parkingLot.getNearestAvailableSlot(entryGate, idealType);
        if (slot != null) {
            return slot;
        }
        if (idealType == SlotType.COMPACT) {
            slot = parkingLot.getNearestAvailableSlot(entryGate, SlotType.MEDIUM);
            if (slot != null)
                return slot;
        }
        if (idealType == SlotType.COMPACT || idealType == SlotType.MEDIUM) {
            slot = parkingLot.getNearestAvailableSlot(entryGate, SlotType.LARGE);
            if (slot != null)
                return slot;
        }
        return null;
    }
}