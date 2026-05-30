package LLD_Practice.VehicleRentalSystem.src.service;

import LLD_Practice.VehicleRentalSystem.src.enums.SelectionCriteria;
import LLD_Practice.VehicleRentalSystem.src.enums.VehicleType;
import LLD_Practice.VehicleRentalSystem.src.model.Booking;
import LLD_Practice.VehicleRentalSystem.src.model.Branch;
import LLD_Practice.VehicleRentalSystem.src.strategy.LowestPriceStrategy;
import LLD_Practice.VehicleRentalSystem.src.strategy.SelectionStrategyFactory;
import LLD_Practice.VehicleRentalSystem.src.strategy.VehicleSelectionStrategy;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookingService {

    // in-memory store for bookings
    private Map<String, Booking> bookingMap;
    private BranchService branchService;

    public BookingService(BranchService branchService) {
        this.bookingMap = new HashMap<>();
        this.branchService = branchService;
    }

    // rent a vehicle for a time slot, returns booked price or -1 if no availability
    public int rentVehicle(VehicleType type, LocalDateTime start, LocalDateTime end, SelectionCriteria criteria) {

        // validations inline
        if (start.isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Past dates are not allowed");
        }
        if (!end.isAfter(start)) {
            throw new RuntimeException("End time must be after start time");
        }
        if (start.isAfter(LocalDateTime.now().plusDays(60))) {
            throw new RuntimeException("Can only book within next 60 days");
        }

        long minutes = Duration.between(start, end).toMinutes();
        if (minutes % 60 != 0) {
            throw new RuntimeException("Booking must be in 1 hour slot multiples");
        }
        long hours = minutes / 60;
        if (hours > 5 * 24) {
            throw new RuntimeException("Max booking is 5 days");
        }

        // get all branches and all bookings
        List<Branch> branches = branchService.getAllBranches();
        List<Booking> allBookings = new ArrayList<>();
        for (Map.Entry<String, Booking> entry : bookingMap.entrySet()) {
            allBookings.add(entry.getValue());
        }

        VehicleSelectionStrategy strategy= SelectionStrategyFactory.getStrategy(criteria);

        // call strategy to pick the branch
        Branch chosen = strategy.select(branches, type, start, end, allBookings);

        if (chosen == null) {
            return -1;
        }

        // calculate price and create booking
        int pricePerHour = chosen.getPriceMap().get(type);
        int totalPrice = pricePerHour * (int) hours;

        Booking booking = new Booking(chosen.getName(), type, start, end, totalPrice);
        bookingMap.put(booking.getId(), booking);

        return totalPrice;
    }

    // return all bookings
    public List<Booking> getAllBookings() {
        List<Booking> list = new ArrayList<>();
        for (Map.Entry<String, Booking> entry : bookingMap.entrySet()) {
            list.add(entry.getValue());
        }
        return list;
    }
}
