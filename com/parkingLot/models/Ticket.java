package com.parkinglot.models;

import com.parkinglot.models.slots.ParkingSlot;
import com.parkinglot.models.vehicles.Vehicle;
import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private final String ticketId;
    private final LocalDateTime entryTime;
    private final Gate entryGate;
    private final Vehicle vehicle;
    private final ParkingSlot assignedSlot;

    public Ticket(Gate entryGate, Vehicle vehicle, ParkingSlot assignedSlot) {
        this.ticketId = UUID.randomUUID().toString();
        this.entryTime = LocalDateTime.now();
        this.entryGate = entryGate;
        this.vehicle = vehicle;
        this.assignedSlot = assignedSlot;
    }

    public String getTicketId() {
        return ticketId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public Gate getEntryGate() {
        return entryGate;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSlot getAssignedSlot() {
        return assignedSlot;
    }
}