package LLD_Practice.ParkingLot;

public class ParkingSpot {
    private boolean isAvailable;
    private int parkingSpotId;
    public ParkingSpot(int parkingSpotId)
    {
        this.isAvailable=true;
        this.parkingSpotId=parkingSpotId;
    }

    public int getParkingSpotId() {
        return parkingSpotId;
    }

    public boolean isParkingSpotAvailable()
    {
        return this.isAvailable;
    }

    public void assignSpot()
    {
        this.isAvailable=false;
    }

    public void freeSpot()
    {
        this.isAvailable=true;
    }
}
