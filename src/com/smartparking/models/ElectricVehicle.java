package com.smartparking.models;

import java.time.Duration;

public class ElectricVehicle extends Vehicle {
    private static final double RATE_PER_HOUR = 12.0; // ₹12/hour
    private static final double DISCOUNT = 0.10; // 10%

    public ElectricVehicle(String ownerName, String vehicleNumber, String mobileNumber)
            throws Exception {
        super(ownerName, vehicleNumber, mobileNumber);
    }

    @Override
    public double calculateFee(Duration duration) {
        long minutes = duration.toMinutes();
        double perMinute = RATE_PER_HOUR / 60.0;
        double raw = minutes * perMinute;
        double discounted = raw * (1.0 - DISCOUNT);
        return Math.max(1.0, discounted); // ensure at least ₹1
    }
}
