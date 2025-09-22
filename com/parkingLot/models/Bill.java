package com.parkinglot.models;

import java.time.LocalDateTime;

public class Bill {
    private final Ticket ticket;
    private final LocalDateTime exitTime;
    private final double baseAmount;
    private final double addOnAmount;
    private final double totalAmount;

    public Bill(Ticket ticket, double baseAmount, double addOnAmount) {
        this.ticket = ticket;
        this.exitTime = LocalDateTime.now();
        this.baseAmount = baseAmount;
        this.addOnAmount = addOnAmount;
        this.totalAmount = baseAmount + addOnAmount;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public double getBaseAmount() {
        return baseAmount;
    }

    public double getAddOnAmount() {
        return addOnAmount;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    @Override
    public String toString() {
        return String.format(
                "Bill{ticketId='%s', duration=%.2f hours, baseAmount=%.2f, addOnAmount=%.2f, totalAmount=%.2f}",
                ticket.getTicketId(),
                java.time.Duration.between(ticket.getEntryTime(), exitTime).toMinutes() / 60.0,
                baseAmount, addOnAmount, totalAmount);
    }
}