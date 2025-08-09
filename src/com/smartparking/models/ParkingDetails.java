package com.smartparking.models;

import java.time.LocalDateTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class ParkingDetails {
    private Vehicle vehicle;
    private String slotId;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private Double fee; // null until exit
    private Duration duration; // null until exit

    private static final DateTimeFormatter DISPLAY_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public ParkingDetails(Vehicle vehicle, String slotId, LocalDateTime entryTime) {
        this.vehicle = vehicle;
        this.slotId = slotId;
        this.entryTime = entryTime;
        this.exitTime = null;
        this.fee = null;
        this.duration = null;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getSlotId() {
        return slotId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public Optional<LocalDateTime> getExitTime() {
        return Optional.ofNullable(exitTime);
    }

    public Optional<Double> getFee() {
        return Optional.ofNullable(fee);
    }

    public Optional<Duration> getDuration() {
        return Optional.ofNullable(duration);
    }

    public void setExitAndFee(LocalDateTime exitTime, Duration duration, double fee) {
        this.exitTime = exitTime;
        this.duration = duration;
        this.fee = fee;
    }

    public String formatEntryTime() {
        return DISPLAY_FMT.format(entryTime);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%s | Slot: %s | Since: %s",
                vehicle.getVehicleNumber(),
                slotId,
                DISPLAY_FMT.format(entryTime)));
        if (exitTime != null) {
            long hours = duration.toHours();
            long minutes = duration.toMinutesPart();
            sb.append(String.format(" | Exit: %s | Duration: %d hr %d min | Fee: ₹%d",
                    DISPLAY_FMT.format(exitTime),
                    hours, minutes,
                    Math.round(fee)));
        }
        return sb.toString();
    }
}
