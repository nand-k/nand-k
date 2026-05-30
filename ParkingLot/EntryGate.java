package LLD_Practice.ParkingLot;

public class EntryGate {
    private final ParkingManager parkingManager;

    public EntryGate(ParkingManager parkingManager)
    {
        this.parkingManager=parkingManager;
    }


    private Ticket generateTicket(Vehicle vehicle,ParkingSpot parkingSpot)
    {
        return new Ticket(vehicle,parkingSpot);
    }

    public Ticket parkVehicle(Vehicle vehicle)
    {
        if(!parkingManager.isParkingSpotAvailable())
        {
            System.out.println("Sorry! Parking spots are full.");
            return null;
        }

        ParkingSpot parkingSpot= parkingManager.getParkingSpot();
        System.out.println("Vehicle is getting parked at: "+parkingSpot.getParkingSpotId());
        parkingManager.assignSpot(parkingSpot);


        return generateTicket(vehicle,parkingSpot);
    }

}
