package com.smartparking.models;

import java.time.Duration;

public class TwoWheeler extends Vehicle {
    private static final double RATE_PER_HALF_HOUR = 5.0;

    public TwoWheeler(String ownerName, String vehicleNumber, String mobileNumber)
            throws Exception {
        super(ownerName, vehicleNumber, mobileNumber);
    }
    @Override
    public double calculateFee(Duration duration) {
        long minutes = duration.toMinutes();
        long halfHourBlocks = (minutes + 29) / 30; // ceil to nearest 30 mins
        return halfHourBlocks * RATE_PER_HALF_HOUR;
    }
}


