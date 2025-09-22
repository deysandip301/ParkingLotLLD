package com.parkinglot;

import com.parkinglot.enums.SlotType;
import com.parkinglot.models.Gate;
import com.parkinglot.models.Ticket;
import com.parkinglot.models.Bill;
import com.parkinglot.models.slots.ParkingSlot;
import com.parkinglot.models.vehicles.Vehicle;
import com.parkinglot.strategies.assignment.ParkingAssignmentStrategy;
import com.parkinglot.strategies.assignment.SlotDistanceComparator;
import com.parkinglot.strategies.fee.FeeCalculationStrategy;
import java.util.*;

public class ParkingLot {
    private static final ParkingLot INSTANCE = new ParkingLot();
    private List<Gate> gates;
    private List<ParkingSlot> allSlots;
    private Map<Gate, Map<SlotType, TreeSet<ParkingSlot>>> availableSlots;
    private ParkingAssignmentStrategy assignmentStrategy;
    private FeeCalculationStrategy feeStrategy;
    private Map<String, Ticket> activeTickets;

    private ParkingLot() {
    }

    public static ParkingLot getInstance() {
        return INSTANCE;
    }

    public void initialize(List<Gate> gates, List<ParkingSlot> slots, ParkingAssignmentStrategy assignmentStrategy,
            FeeCalculationStrategy feeStrategy) {
        this.gates = gates;
        this.allSlots = slots;
        this.assignmentStrategy = assignmentStrategy;
        this.feeStrategy = feeStrategy;
        this.activeTickets = new HashMap<>();
        this.availableSlots = new HashMap<>();

        for (Gate gate : gates) {
            this.availableSlots.put(gate, new HashMap<>());
            for (SlotType type : SlotType.values()) {
                this.availableSlots.get(gate).put(type, new TreeSet<>(new SlotDistanceComparator(gate)));
            }
        }
        for (ParkingSlot slot : slots) {
            if (slot.isAvailable())
                addSlotToSets(slot);
        }
    }

    public ParkingSlot assignSlot(Vehicle vehicle, Gate entryGate) {
        ParkingSlot assignedSlot = assignmentStrategy.findSlot(this, vehicle, entryGate);
        if (assignedSlot != null) {
            removeSlotFromAllSets(assignedSlot);
            assignedSlot.setAvailable(false);
            System.out.printf("Assigned slot %s to vehicle %s from gate %d.\n", assignedSlot.getSlotId(),
                    vehicle.getLicensePlate(), entryGate.getGateId());
        } else {
            System.out.printf("No slot available for vehicle %s from gate %d.\n", vehicle.getLicensePlate(),
                    entryGate.getGateId());
        }
        return assignedSlot;
    }

    public void releaseSlot(ParkingSlot slot) {
        slot.setAvailable(true);
        addSlotToSets(slot);
        System.out.printf("Slot %s is now available.\n", slot.getSlotId());
    }

    public ParkingSlot getNearestAvailableSlot(Gate gate, SlotType slotType) {
        TreeSet<ParkingSlot> slots = this.availableSlots.get(gate).get(slotType);
        return slots.isEmpty() ? null : slots.first();
    }

    private void removeSlotFromAllSets(ParkingSlot slot) {
        for (Gate gate : gates) {
            this.availableSlots.get(gate).get(slot.getSlotType()).remove(slot);
        }
    }

    private void addSlotToSets(ParkingSlot slot) {
        for (Gate gate : gates) {
            this.availableSlots.get(gate).get(slot.getSlotType()).add(slot);
        }
    }

    public Ticket assignSlotWithTicket(Vehicle vehicle, Gate entryGate) {
        ParkingSlot assignedSlot = assignSlot(vehicle, entryGate);
        if (assignedSlot != null) {
            Ticket ticket = new Ticket(entryGate, vehicle, assignedSlot);
            activeTickets.put(ticket.getTicketId(), ticket);
            return ticket;
        }
        return null;
    }

    public Bill processExit(Ticket ticket) {
        if (ticket == null || !activeTickets.containsKey(ticket.getTicketId())) {
            System.out.println("Invalid ticket!");
            return null;
        }

        Bill bill = feeStrategy.calculateFee(ticket);
        releaseSlot(ticket.getAssignedSlot());
        activeTickets.remove(ticket.getTicketId());

        System.out.printf("Vehicle %s exited. %s\n",
                ticket.getVehicle().getLicensePlate(), bill.toString());
        return bill;
    }
}