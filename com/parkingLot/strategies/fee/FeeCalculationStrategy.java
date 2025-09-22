package com.parkinglot.strategies.fee;

import com.parkinglot.models.Bill;
import com.parkinglot.models.Ticket;

public interface FeeCalculationStrategy {
    Bill calculateFee(Ticket ticket);
}