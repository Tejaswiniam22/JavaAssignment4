package com.smartparking.services;


import com.smartparking.models.*;
import com.smartparking.exceptions.*;
import java.time.LocalDateTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.io.FileWriter;
import java.io.IOException;

public class ParkingSystem {
    private final Queue<String> availableSlots;
    private final Map<String, ParkingDetails> parkedMap;
    private final Set<Vehicle> parkedSet;
    private final Map<String, List<ParkingDetails>> historyMap;

    private static final DateTimeFormatter PRINT_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public ParkingSystem(int totalSlots) {
        this.availableSlots = new LinkedList<>();
        for (int i = 1; i <= totalSlots; i++) {
            availableSlots.offer("P" + i);
        }
        this.parkedMap = new HashMap<>();
        this.parkedSet = new HashSet<>();
        this.historyMap = new HashMap<>();
    }

    public synchronized void parkVehicle(Vehicle v) throws ParkingLotFull{
        parkVehicleAt(v, LocalDateTime.now());
    }

    public synchronized void parkVehicleAt(Vehicle v, LocalDateTime entryTime) throws ParkingLotFull {
        if (parkedSet.contains(v)) {
            throw new IllegalArgumentException("Vehicle already parked: " + v.getVehicleNumber());
        }
        String slot = availableSlots.poll();
        if (slot == null) {
            throw new ParkingLotFull("Parking lot is full. No available slots.");
        }
        ParkingDetails pd = new ParkingDetails(v, slot, entryTime);
        parkedMap.put(v.getVehicleNumber(), pd);
        parkedSet.add(v);
        historyMap.computeIfAbsent(v.getVehicleNumber(), k -> new ArrayList<>()).add(pd);

        System.out.printf("Vehicle added: %s | Slot: %s | Entry Time: %s%n",
                v.getVehicleNumber(), slot, PRINT_FMT.format(entryTime));
    }


    public synchronized void exitVehicle(String vehicleNumber) throws InvalidExit {
        ParkingDetails pd = parkedMap.get(vehicleNumber);
        if (pd == null) {
            throw new InvalidExit("Vehicle not found in parking: " + vehicleNumber);
        }
        LocalDateTime exitTime = LocalDateTime.now();
        Duration duration = Duration.between(pd.getEntryTime(), exitTime);
        double feeRaw = pd.getVehicle().calculateFee(duration);
        long feeRounded = Math.round(feeRaw);

        pd.setExitAndFee(exitTime, duration, feeRounded);

        availableSlots.offer(pd.getSlotId());
        parkedMap.remove(vehicleNumber);
        parkedSet.remove(pd.getVehicle());

        System.out.printf("Vehicle exited: %s | Duration: %d hours %d mins | Fee: ₹%d%n",
                vehicleNumber,
                duration.toHours(),
                duration.toMinutes() % 60,
                feeRounded);
    }

    public void printCurrentParkedVehicles() {
        if (parkedMap.isEmpty()) {
            System.out.println("No vehicles currently parked.");
            return;
        }
        System.out.println("Vehicles currently parked:");
        int i = 1;
        for (ParkingDetails pd : parkedMap.values()) {
            System.out.printf("%d. %s - Since: %s%n",
                    i++,
                    pd.getVehicle().getVehicleNumber() + " (" + pd.getVehicle().getClass().getSimpleName() + ")",
                    PRINT_FMT.format(pd.getEntryTime()));
        }
    }
    public void printHistoryForVehicle(String vehicleNumber) {
        List<ParkingDetails> list = historyMap.get(vehicleNumber);
        if (list == null || list.isEmpty()) {
            System.out.println("No history for vehicle: " + vehicleNumber);
            return;
        }
        System.out.println("History for " + vehicleNumber + ":");
        for (ParkingDetails pd : list) {
            System.out.println(pd.toString());
        }
    }

    public void generateAdminReport() {
        System.out.println("[Admin Report]");

        long totalParkingEvents = historyMap.values().stream().mapToLong(List::size).sum();
        System.out.printf("- Total Parking Events: %d%n", totalParkingEvents);

        Map<String, Long> countCurrentPerType = parkedMap.values().stream()
                .collect(Collectors.groupingBy(pd -> pd.getVehicle().getClass().getSimpleName(),
                        Collectors.counting()));

        countCurrentPerType.forEach((type, count) ->
                System.out.printf("- Currently Parked %s: %d%n", type, count));

        Map<String, Long> totalCountPerType = historyMap.values().stream()
                .flatMap(List::stream)
                .collect(Collectors.groupingBy(pd -> pd.getVehicle().getClass().getSimpleName(),
                        Collectors.counting()));

        totalCountPerType.forEach((type, count) ->
                System.out.printf("- Total %s Events: %d%n", type, count));

        Duration threshold = Duration.ofHours(3);
        List<ParkingDetails> twoWheelersLong = parkedMap.values().stream()
                .filter(pd -> pd.getVehicle() instanceof com.smartparking.models.TwoWheeler)
                .filter(pd -> Duration.between(pd.getEntryTime(), LocalDateTime.now()).compareTo(threshold) > 0)
                .collect(Collectors.toList());

        System.out.printf("- 2-Wheelers currently parked > 3 hours: %d%n", twoWheelersLong.size());
        twoWheelersLong.forEach(pd -> System.out.println("  * " + pd.getVehicle().getVehicleNumber() + " since " + PRINT_FMT.format(pd.getEntryTime())));
    }

    public void exportSummaryToCsv(String filepath) {
        try (FileWriter fw = new FileWriter(filepath)) {
            fw.append("VehicleNumber,VehicleType,Owner,Mobile,Slot,EntryTime,ExitTime,DurationMinutes,Fee\n");
            historyMap.values().stream()
                    .flatMap(List::stream)
                    .forEach(pd -> {
                        try {
                            String exit = pd.getExitTime().map(t -> PRINT_FMT.format(t)).orElse("");
                            String dur = pd.getDuration().map(d -> Long.toString(d.toMinutes())).orElse("");
                            String fee = pd.getFee().map(f -> Long.toString(Math.round(f))).orElse("");
                            fw.append(String.join(",",
                                    pd.getVehicle().getVehicleNumber(),
                                    pd.getVehicle().getClass().getSimpleName(),
                                    pd.getVehicle().getOwnerName(),
                                    pd.getVehicle().getMobileNumber(),
                                    pd.getSlotId(),
                                    PRINT_FMT.format(pd.getEntryTime()),
                                    exit,
                                    dur,
                                    fee
                            ));
                            fw.append("\n");
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    });
            System.out.println("Exported summary to CSV: " + filepath);
        } catch (IOException e) {
            System.err.println("Failed to write CSV: " + e.getMessage());
        }
    }
}


