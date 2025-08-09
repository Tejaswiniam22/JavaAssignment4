package com.smartparking.exceptions;

public class ParkingLotFull extends RuntimeException {
    public ParkingLotFull(String message) {
        super(message);
    }
}
