package com.smartparking.roles;


import com.smartparking.models.Vehicle;
import com.smartparking.services.ParkingSystem;

public class User implements UserActions {
    private String name;
    private String mobile;

    public User(String name, String mobile) {
        this.name = name;
        this.mobile = mobile;
    }

    @Override
    public void parkVehicle(Vehicle vehicle, ParkingSystem system) throws Exception {
        system.parkVehicle(vehicle);
    }

    @Override
    public void unparkVehicle(String vehicleNumber, ParkingSystem system) throws Exception {
        system.exitVehicle(vehicleNumber);
    }

    @Override
    public void viewParkingHistory(String vehicleNumber, ParkingSystem system) {
        system.printHistoryForVehicle(vehicleNumber);
    }

    @Override
    public void viewParkingHistory(String vehicleNumber) {

    }
}
