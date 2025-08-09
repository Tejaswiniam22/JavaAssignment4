package com.smartparking.models;

import java.time.Duration;

public class FourWheeler extends Vehicle {
    private static final double RATE_PER_HOUR = 20.0;

    public FourWheeler(String ownerName, String vehicleNumber, String mobileNumber)
            throws Exception {
        super(ownerName, vehicleNumber, mobileNumber);
    }

    @Override
    public double calculateFee(Duration duration) {
        long minutes = duration.toMinutes();
        long hours = (minutes + 59) / 60; // ceil to nearest hour
        return hours * RATE_PER_HOUR;
    }
}

