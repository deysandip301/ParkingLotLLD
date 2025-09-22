# Parking Lot Management System - Low Level Design

A comprehensive parking lot management system implementing multiple design patterns and optimized algorithms for efficient slot assignment and billing.

## 🏗️ Architecture Overview

This system demonstrates enterprise-level design with clean architecture principles, implementing several key design patterns for scalability and maintainability.

### Core Design Patterns

1. **Singleton Pattern** - ParkingLot centralized management
2. **Strategy Pattern** - Pluggable assignment and fee calculation algorithms  
3. **Decorator Pattern** - Stackable add-on services (EV charging, car wash)

## 🚀 Key Features

### Smart Slot Assignment
- **O(log k) complexity** using TreeSet optimization
- Nearest slot assignment based on entry gate distances
- Intelligent fallback system (Compact → Medium → Large)
- Real-time availability tracking

### Vehicle Support
- **Bikes** - Require compact slots
- **Cars** - Require medium slots  
- **Trucks** - Require large slots

### Add-on Services (Decorator Pattern)
- **EV Charging Stations** - Additional hourly rates
- **Car Wash Services** - Fixed service charges
- **Stackable Services** - Multiple decorators on single slots

### Billing System
- Time-based fee calculation
- Automatic service charge inclusion
- Comprehensive ticket management from entry to exit

## 📁 Project Structure

```
com/parkingLot/
├── Main.java                          # Demo application
├── ParkingLot.java                     # Singleton main controller
├── enums/
│   ├── SlotType.java                   # COMPACT, MEDIUM, LARGE
│   ├── VehicleType.java                # MOTORCYCLE, CAR, TRUCK
│   └── ParkingSlotStatus.java          # AVAILABLE, OCCUPIED
├── models/
│   ├── Gate.java                       # Entry/exit points
│   ├── Ticket.java                     # Parking ticket tracking
│   ├── Bill.java                       # Billing information
│   ├── slots/
│   │   ├── ParkingSlot.java           # Abstract base class
│   │   ├── CompactSlot.java           # Small vehicle slots
│   │   ├── MediumSlot.java            # Medium vehicle slots
│   │   └── LargeSlot.java             # Large vehicle slots
│   └── vehicles/
│       ├── Vehicle.java               # Abstract vehicle base
│       ├── Bike.java                  # Motorcycle implementation
│       ├── Car.java                   # Car implementation
│       └── Truck.java                 # Truck implementation
├── strategies/
│   ├── assignment/
│   │   ├── ParkingAssignmentStrategy.java        # Strategy interface
│   │   ├── NearestSlotWithFallbackStrategy.java # Nearest + fallback logic
│   │   └── SlotDistanceComparator.java          # Distance-based sorting
│   └── fee/
│       ├── FeeCalculationStrategy.java  # Fee strategy interface
│       └── HourlyPricingStrategy.java   # Time-based pricing
└── decorators/
    ├── AddOnDecorator.java             # Abstract decorator base
    ├── ChargingSlotDecorator.java      # EV charging add-on
    └── CleaningServiceDecorator.java   # Car wash add-on
```

## 🔧 Technical Implementation

### TreeSet Optimization
- **Pre-computed distances** from each slot to every gate
- **Priority queues** per gate, sorted by distance
- **Logarithmic slot assignment** instead of linear search
- **Dynamic availability management** with efficient add/remove operations

### Strategy Pattern Implementation
```java
// Pluggable assignment strategies
ParkingAssignmentStrategy assignmentStrategy = new NearestSlotWithFallbackStrategy();

// Pluggable fee calculation strategies  
FeeCalculationStrategy feeStrategy = new HourlyPricingStrategy();
```

### Decorator Pattern Implementation
```java
// Stack multiple services on a single slot
ParkingSlot premiumSlot = new ChargingSlotDecorator(
    new CleaningServiceDecorator(baseSlot)
);
```

## 🎯 Usage Example

```java
// Initialize system
ParkingLot parkingLot = ParkingLot.getInstance();
parkingLot.initialize(gates, slots, assignmentStrategy, feeStrategy);

// Vehicle entry with ticket generation
Vehicle car = new Car("KA-01-HH-1234");
Ticket ticket = parkingLot.assignSlotWithTicket(car, entryGate);

// Vehicle exit with billing
Bill bill = parkingLot.processExit(ticket);
System.out.println("Total amount: $" + bill.getTotalAmount());
```

## 🧪 Demo Scenarios

The `Main.java` demonstrates:
- Multi-vehicle type handling (bikes, cars, trucks)
- Distance-based slot assignment from different gates
- Decorator pattern with service add-ons
- Complete entry-to-exit flow with billing
- Slot availability after vehicle exits

## 🏆 Design Principles

- **SOLID Principles** - Single responsibility, open/closed, dependency inversion
- **Clean Architecture** - Separation of concerns across layers
- **Design Patterns** - Strategic use of proven patterns
- **Performance Optimization** - Efficient algorithms and data structures
- **Extensibility** - Easy addition of new vehicle types, slot types, and services

## 🚀 Future Enhancements

- **Multi-floor support** with floor-based assignment strategies
- **Dynamic pricing** based on demand and time of day
- **Reservation system** for advance booking
- **Payment integration** with multiple payment methods
- **Real-time monitoring** dashboard
- **Mobile app integration** with QR code scanning

## 📊 Performance Metrics

- **Slot Assignment**: O(log k) where k = available slots
- **Space Complexity**: O(n×g) where n = slots, g = gates  
- **Concurrent Support**: Thread-safe singleton implementation
- **Memory Efficient**: TreeSet-based slot management

---

*Built with Java, demonstrating enterprise-level low-level design principles and patterns.*