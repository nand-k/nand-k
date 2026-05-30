package LLD_Practice.ParkingLot;


import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

enum VehicleType{
    BIKE,CAR,TRUCK
}
public class ParkingLotService {

    public static void main(String[] args)
    {
        ParkingManager parkingManager= new ParkingManager();

        EntryGate entryGate =new EntryGate(parkingManager);
        ExitGate exitGate =new ExitGate(parkingManager);

        parkingManager.addParkingSpot(new ParkingSpot(1));
        parkingManager.addParkingSpot(new ParkingSpot(2));


        Ticket ticket1=entryGate.parkVehicle(new Vehicle(VehicleType.BIKE,"BR19D1"));
        Ticket ticket2=entryGate.parkVehicle(new Vehicle(VehicleType.CAR,"BR19D2"));
        Ticket ticket3=entryGate.parkVehicle(new Vehicle(VehicleType.CAR,"BR19D3"));
        Ticket ticket4=entryGate.parkVehicle(new Vehicle(VehicleType.CAR,"BR19D4"));

        exitGate.moveVehicleOut(ticket2);
        Ticket ticket5=entryGate.parkVehicle(new Vehicle(VehicleType.CAR,"BR19D4"));






    }

}
