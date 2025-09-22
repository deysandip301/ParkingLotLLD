package com.parkinglot.models;

import java.util.Objects;

public class Gate {
    private final int gateId;

    public Gate(int gateId) {
        this.gateId = gateId;
    }

    public int getGateId() {
        return gateId;
    }
}