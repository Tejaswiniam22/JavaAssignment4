import com.smartparking.models.ElectricVehicle;
import com.smartparking.models.FourWheeler;
import com.smartparking.models.TwoWheeler;
import com.smartparking.models.Vehicle;
import com.smartparking.roles.Admin;
import com.smartparking.roles.User;
import com.smartparking.services.ParkingSystem;

import java.time.LocalDateTime;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception{

        ParkingSystem system = new ParkingSystem(5);
        Admin admin = new Admin("SuperAdmin");
        User user1 = new User("Raj", "9876543210");

        Vehicle v1 = new FourWheeler("Teju AM", "MH12AB1234", "9876543210");
        Vehicle v2 = new ElectricVehicle("Anu Rao", "MH14XY5678", "9123456789");
        Vehicle v3 = new TwoWheeler("Suresh", "DL09ZZ0001", "9988776655");


        system.parkVehicleAt(v1, LocalDateTime.now().minusHours(4).minusMinutes(15));
        system.parkVehicle(v2);
        system.parkVehicleAt(v3, LocalDateTime.now().minusHours(1).minusMinutes(20));
        admin.viewAllParked(system);
        system.exitVehicle(v1.getVehicleNumber());
        user1.viewParkingHistory(v1.getVehicleNumber());
        admin.generateReport(system);
        admin.exportSummaryCsv(system, "parking_summary.csv");
    }
}
