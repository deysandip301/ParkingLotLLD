package com.parkinglot.strategies.fee;

import com.parkinglot.models.Bill;
import com.parkinglot.models.Ticket;
import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyPricingStrategy implements FeeCalculationStrategy {

    @Override
    public Bill calculateFee(Ticket ticket) {
        LocalDateTime exitTime = LocalDateTime.now();
        Duration duration = Duration.between(ticket.getEntryTime(), exitTime);
        double hours = Math.ceil(duration.toMinutes() / 60.0); // Round up to next hour

        double baseAmount = hours * ticket.getAssignedSlot().getBaseRate();
        double addOnAmount = ticket.getAssignedSlot().getAdditionalCharges();

        return new Bill(ticket, baseAmount, addOnAmount);
    }
}