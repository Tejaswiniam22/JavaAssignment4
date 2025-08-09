package com.smartparking.roles;

import com.smartparking.services.ParkingSystem;

public interface AdminActions {
    void viewAllParked(ParkingSystem system);
    void generateReport(ParkingSystem system);
    void exportSummaryCsv(ParkingSystem system, String filepath);
}
