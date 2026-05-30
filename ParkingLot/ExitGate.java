package LLD_Practice.ParkingLot;

public class ExitGate {
    final ParkingManager parkingManager;
    public ExitGate(ParkingManager parkingManager)
    {
        this.parkingManager=parkingManager;
    }

    private void processPayment(Ticket ticket)
    {
        System.out.println("Payment is Processed");
    }
    private void makeParkingSpotAvailable(Ticket ticket)
    {
        parkingManager.freeParkingSpot(ticket.getParkingSpot());
    }

    public void moveVehicleOut(Ticket ticket)
    {
        processPayment(ticket);
        makeParkingSpotAvailable(ticket);
        System.out.println("Vehicle Exited!! ,VehicleNumber: " +ticket.getVehicleNumer());

    }



}
