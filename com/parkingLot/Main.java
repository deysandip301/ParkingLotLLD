package com.parkinglot;

import com.parkinglot.models.Gate;
import com.parkinglot.models.Ticket;
import com.parkinglot.models.Bill;
import com.parkinglot.models.slots.CompactSlot;
import com.parkinglot.models.slots.MediumSlot;
import com.parkinglot.models.slots.LargeSlot;
import com.parkinglot.models.slots.ParkingSlot;
import com.parkinglot.models.vehicles.Bike;
import com.parkinglot.models.vehicles.Car;
import com.parkinglot.models.vehicles.Truck;
import com.parkinglot.models.vehicles.Vehicle;
import com.parkinglot.decorators.ChargingSlotDecorator;
import com.parkinglot.decorators.CleaningServiceDecorator;
import com.parkinglot.strategies.assignment.NearestSlotWithFallbackStrategy;
import com.parkinglot.strategies.fee.HourlyPricingStrategy;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("Parking Lot System Demo\n");

        Gate gate1 = new Gate(1);
        Gate gate2 = new Gate(2);
        List<Gate> gates = List.of(gate1, gate2);

        ParkingSlot c1 = new CompactSlot("C1", 10, Map.of(gate1, 15, gate2, 120));
        ParkingSlot c2 = new CompactSlot("C2", 10, Map.of(gate1, 20, gate2, 125));
        
        ParkingSlot m1 = new MediumSlot("M1", 20, Map.of(gate1, 10, gate2, 100));
        ParkingSlot m2 = new MediumSlot("M2", 20, Map.of(gate1, 5, gate2, 110));
        ParkingSlot m3 = new MediumSlot("M3", 20, Map.of(gate1, 120, gate2, 8));
        
        ParkingSlot l1 = new LargeSlot("L1", 30, Map.of(gate1, 25, gate2, 95));
        
        ParkingSlot evSlot = new ChargingSlotDecorator(m1);
        ParkingSlot washSlot = new CleaningServiceDecorator(m2);
        ParkingSlot premiumSlot = new ChargingSlotDecorator(new CleaningServiceDecorator(m3));
        
        
        List<ParkingSlot> slots = List.of(c1, c2, evSlot, washSlot, premiumSlot, l1);

        ParkingLot parkingLot = ParkingLot.getInstance();
        parkingLot.initialize(gates, slots, new NearestSlotWithFallbackStrategy(), new HourlyPricingStrategy());

        System.out.println("Vehicle Entry & Slot Assignment");

        Vehicle bike1 = new Bike("KA-01-BB-1234");
        Vehicle car1 = new Car("KA-01-HH-1234");
        Vehicle car2 = new Car("KA-01-HH-5678");
        Vehicle truck1 = new Truck("KA-01-TT-9999");

        Ticket bikeTicket = parkingLot.assignSlotWithTicket(bike1, gate1);
        Ticket carTicket1 = parkingLot.assignSlotWithTicket(car1, gate1);
        Ticket carTicket2 = parkingLot.assignSlotWithTicket(car2, gate2);
        Ticket truckTicket = parkingLot.assignSlotWithTicket(truck1, gate1);

        System.out.println("\nBilling & Exit Simulation");
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        if (bikeTicket != null) {
            Bill bikeBill = parkingLot.processExit(bikeTicket);
            System.out.println("Bike Bill: " + bikeBill);
        }

        if (carTicket1 != null) {
            Bill carBill1 = parkingLot.processExit(carTicket1);
            System.out.println("Car1 Bill: " + carBill1);
        }

        if (carTicket2 != null) {
            Bill carBill2 = parkingLot.processExit(carTicket2);
            System.out.println("Car2 Bill: " + carBill2);
        }

        if (truckTicket != null) {
            Bill truckBill = parkingLot.processExit(truckTicket);
            System.out.println("Truck Bill: " + truckBill);
        }

        System.out.println("\nRe-entry Test");

        Vehicle car3 = new Car("KA-01-HH-3333");
        Ticket carTicket3 = parkingLot.assignSlotWithTicket(car3, gate1);

        System.out.println("\nDemo Complete");
    }
}