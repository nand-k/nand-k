package LLD_Practice.ParkingLot;

import java.util.ArrayList;

public class ParkingManager {
    ArrayList<ParkingSpot> parkingSpots= new ArrayList<>();

    public void addParkingSpot(ParkingSpot parkingSpot)
    {
        this.parkingSpots.add(parkingSpot);
    }
    public void removeParkingSpot(ParkingSpot parkingSpot)
    {
        this.parkingSpots.remove(parkingSpot);
    }

    public boolean isParkingSpotAvailable()
    {
        for(ParkingSpot parkingSpot : parkingSpots)
        {
            if(parkingSpot.isParkingSpotAvailable()) return true;
        }

        return false;
    }

    public ParkingSpot getParkingSpot()
    {
        for(ParkingSpot parkingSpot : parkingSpots)
        {
            if(parkingSpot.isParkingSpotAvailable()) return parkingSpot;
        }

        throw new RuntimeException("PARKING SPOTS ARE FULL!");
    }

    public void assignSpot(ParkingSpot parkingSpot)
    {
        parkingSpot.assignSpot();
    }

    public void freeParkingSpot(ParkingSpot parkingSpot)
    {
        parkingSpot.freeSpot();
    }
}
