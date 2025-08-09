package com.smartparking.roles;

import com.smartparking.models.Vehicle;
import com.smartparking.services.ParkingSystem;
import com.smartparking.exceptions.ParkingLotFull;
import com.smartparking.exceptions.InvalidVehicleNumber;
import com.smartparking.exceptions.InvalidMobileNumber;
import com.smartparking.exceptions.InvalidExit;

public interface UserActions {
    void parkVehicle(Vehicle vehicle, ParkingSystem system) throws Exception;
    void unparkVehicle(String vehicleNumber, ParkingSystem system) throws Exception;
    void viewParkingHistory(String vehicleNumber, ParkingSystem system);

    void viewParkingHistory(String vehicleNumber);
}

