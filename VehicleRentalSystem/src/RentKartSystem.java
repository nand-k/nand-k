package LLD_Practice.VehicleRentalSystem.src;


import LLD_Practice.VehicleRentalSystem.src.enums.SelectionCriteria;
import LLD_Practice.VehicleRentalSystem.src.enums.VehicleType;
import LLD_Practice.VehicleRentalSystem.src.model.Booking;
import LLD_Practice.VehicleRentalSystem.src.model.Branch;
import LLD_Practice.VehicleRentalSystem.src.service.BookingService;
import LLD_Practice.VehicleRentalSystem.src.service.BranchService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class RentKartSystem {

    private static RentKartSystem instance;
    private BranchService branchService;
    private BookingService bookingService;

    private RentKartSystem() {
        this.branchService = new BranchService();
        this.bookingService = new BookingService(branchService);
    }

    public static RentKartSystem getInstance() {
        if (instance == null) {
            instance = new RentKartSystem();
        }
        return instance;
    }

    // onboard a new branch
    public void addBranch(String name) {
        branchService.addBranch(name);
        System.out.println("Branch added: " + name);
    }

    // add vehicles of a type to a branch
    public void addVehicle(String branchName, VehicleType type, int count, int pricePerHour) {
        branchService.addVehicle(branchName, type, count, pricePerHour);
        System.out.println("Added " + count + " " + type + " to " + branchName + " at Rs " + pricePerHour + " per hour");
    }

    // rent a vehicle
    public void rentVehicle(VehicleType type, LocalDateTime start, LocalDateTime end, SelectionCriteria criteria) {
        int price = bookingService.rentVehicle(type, start, end,criteria);
        if (price == -1) {
            System.out.println("No availability");
        } else {
            System.out.println(type + " booked with price " + price + "rs.");
        }
    }

    // display all currently booked vehicles across branches
    public void getAllBookedVehicles() {
        List<Booking> bookings = bookingService.getAllBookings();
        System.out.println("---- Booked Vehicles ----");
        // group bookings by branch
        Map<String, List<Booking>> byBranch = new java.util.HashMap<>();
        for (int i = 0; i < bookings.size(); i++) {
            Booking b = bookings.get(i);
            if (!byBranch.containsKey(b.getBranchName())) {
                byBranch.put(b.getBranchName(), new java.util.ArrayList<>());
            }
            byBranch.get(b.getBranchName()).add(b);
        }
        for (Map.Entry<String, List<Booking>> entry : byBranch.entrySet()) {
            System.out.println("> " + entry.getKey() + ":");
            List<Booking> list = entry.getValue();
            for (int i = 0; i < list.size(); i++) {
                Booking b = list.get(i);
                System.out.println("    " + b.getType() + " is booked from " + b.getStart() + " to " + b.getEnd() + " for Rs " + b.getPrice());
            }
        }
    }

    // display all available vehicles across branches
    public void getAllAvailableVehicles() {
        List<Branch> branches = branchService.getAllBranches();
        List<Booking> allBookings = bookingService.getAllBookings();
        System.out.println("---- Available Vehicles ----");
        for (int i = 0; i < branches.size(); i++) {
            Branch branch = branches.get(i);
            System.out.print(branch.getName() + ": ");
            Map<VehicleType, Integer> inv = branch.getInventory();
            boolean first = true;
            for (Map.Entry<VehicleType, Integer> entry : inv.entrySet()) {
                VehicleType type = entry.getKey();
                int totalCount = entry.getValue();

                // count how many of this type at this branch are currently booked
                int bookedCount = 0;
                for (int j = 0; j < allBookings.size(); j++) {
                    Booking b = allBookings.get(j);
                    if (b.getBranchName().equals(branch.getName()) && b.getType() == type) {
                        bookedCount++;
                    }
                }

                int available = totalCount - bookedCount;
                if (available <= 0) {
                    continue;
                }

                if (!first) {
                    System.out.print(", ");
                }
                int price = branch.getPriceMap().get(type);
                System.out.print(available + " " + type + " available for Rs " + price);
                first = false;
            }
            System.out.println();
        }
    }
}
