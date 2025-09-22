package com.parkinglot.strategies.assignment;

import com.parkinglot.ParkingLot;
import com.parkinglot.models.Gate;
import com.parkinglot.models.slots.ParkingSlot;
import com.parkinglot.models.vehicles.Vehicle;

public interface ParkingAssignmentStrategy {
    ParkingSlot findSlot(ParkingLot parkingLot, Vehicle vehicle, Gate entryGate);
}