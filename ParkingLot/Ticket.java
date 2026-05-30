package LLD_Practice.ParkingLot;

import java.time.LocalTime;

public class Ticket {
    private String vehicleNumer;
    private ParkingSpot parkingSpot;
    private LocalTime entryTime;

    public Ticket(Vehicle vehicle, ParkingSpot parkingSpot)
    {
        this.vehicleNumer=vehicle.getVehicleNumber();
        this.parkingSpot=parkingSpot;
        this.entryTime= LocalTime.now();

    }

    public String getVehicleNumer() {
        return vehicleNumer;
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public LocalTime getEntryTime() {
        return entryTime;
    }

}
