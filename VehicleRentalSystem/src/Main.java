package LLD_Practice.VehicleRentalSystem.src;

import LLD_Practice.VehicleRentalSystem.src.enums.SelectionCriteria;
import LLD_Practice.VehicleRentalSystem.src.enums.VehicleType;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        RentKartSystem system = RentKartSystem.getInstance();

        // onboard branches
        system.addBranch("bellandur");
        system.addBranch("indiranagar");
        system.addBranch("koramangala");

        // add vehicles to bellandur
        system.addVehicle("bellandur", VehicleType.SEDAN, 3, 10);
        system.addVehicle("bellandur", VehicleType.BIKE, 3, 20);
        system.addVehicle("bellandur", VehicleType.SUV, 2, 12);

        // add vehicles to indiranagar
        system.addVehicle("indiranagar", VehicleType.SEDAN, 3, 11);
        system.addVehicle("indiranagar", VehicleType.BIKE, 3, 30);
        system.addVehicle("indiranagar", VehicleType.HATCHBACK, 4, 8);

        // add vehicles to koramangala
        system.addVehicle("koramangala", VehicleType.BIKE, 10, 3);
        system.addVehicle("koramangala", VehicleType.SEDAN, 4, 10);
        system.addVehicle("koramangala", VehicleType.SUV, 1, 15);

        System.out.println();

        // booking slot: 2 hours
        LocalDateTime start = LocalDateTime.now().plusDays(1);
        LocalDateTime end = start.plusHours(2);

        system.rentVehicle(VehicleType.SUV, start, end, SelectionCriteria.LOWEST_PRICE);
        system.rentVehicle(VehicleType.SUV, start, end, SelectionCriteria.LOWEST_PRICE);
        system.rentVehicle(VehicleType.SUV, start, end,SelectionCriteria.LOWEST_PRICE);
        system.rentVehicle(VehicleType.SUV, start, end,SelectionCriteria.LOWEST_PRICE);

        System.out.println();

        // display all available vehicles
        system.getAllAvailableVehicles();
        System.out.println();

        // display all booked vehicles
        system.getAllBookedVehicles();

    }
}
