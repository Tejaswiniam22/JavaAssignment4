package com.smartparking.roles;


import com.smartparking.services.ParkingSystem;

public class Admin implements AdminActions {
    private String name;
    public Admin(String name) { this.name = name; }

    @Override
    public void viewAllParked(ParkingSystem system) {
        system.printCurrentParkedVehicles();
    }

    @Override
    public void generateReport(ParkingSystem system) {
        system.generateAdminReport();
    }

    @Override
    public void exportSummaryCsv(ParkingSystem system, String filepath) {
        system.exportSummaryToCsv(filepath);
    }
}
