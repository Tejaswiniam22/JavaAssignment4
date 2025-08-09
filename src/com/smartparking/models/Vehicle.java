package com.smartparking.models;

import com.smartparking.exceptions.InvalidMobileNumber;
import com.smartparking.exceptions.InvalidVehicleNumber;

import java.time.Duration;
import java.util.Objects;

public abstract class Vehicle {
    protected String ownerName;
    protected String vehicleNumber;
    protected String mobileNumber;

    private static final String OWNER_REGEX = "^[A-Za-z ]+$";
    private static final String VEHICLE_REGEX = "^[A-Z]{2}\\d{2}[A-Z]{2}\\d{4}$";
    private static final String MOBILE_REGEX = "^\\d{10}$";


    public Vehicle(String ownerName, String vehicleNumber, String mobileNumber) throws InvalidVehicleNumber, InvalidMobileNumber {

        if (ownerName == null || !ownerName.matches(OWNER_REGEX)) {
            throw new IllegalArgumentException("Owner name must contain alphabets and spaces only.");
        }
        if (vehicleNumber == null) {
            throw new IllegalArgumentException("Vehicle number cannot be null.");
        }
        String normalizedNumber = vehicleNumber.toUpperCase().trim();
        if (!normalizedNumber.matches(VEHICLE_REGEX)) {
            throw new InvalidVehicleNumber("Vehicle number must be like XX00XX0000 (e.g., MH12AB1234).");
        }

        if (mobileNumber == null || !mobileNumber.matches(MOBILE_REGEX)) {
            throw new InvalidMobileNumber("Mobile number must be exactly 10 digits.");
        }
        this.ownerName = ownerName;
        this.vehicleNumber = vehicleNumber;
        this.mobileNumber = mobileNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public abstract double calculateFee(Duration duration);

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Vehicle vehicle = (Vehicle) o;
        // equality based solely on vehicle number
        return Objects.equals(vehicleNumber, vehicle.vehicleNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vehicleNumber);
    }

    @Override
    public String toString() {
        return String.format("%s (%s) Owner: %s, Mobile: %s",
                vehicleNumber, this.getClass().getSimpleName(), ownerName, mobileNumber);
    }

}
