package com.smartparking.exceptions;

public class InvalidVehicleNumber extends RuntimeException {
    public InvalidVehicleNumber(String message) {
        super(message);
    }
}
