package LLD_Practice.VehicleRentalSystem.src.strategy;


import LLD_Practice.VehicleRentalSystem.src.enums.VehicleType;
import LLD_Practice.VehicleRentalSystem.src.model.Booking;
import LLD_Practice.VehicleRentalSystem.src.model.Branch;

import java.time.LocalDateTime;
import java.util.List;

public interface VehicleSelectionStrategy {

    // returns the chosen branch for the given type and time slot, null if none available
    Branch select(List<Branch> branches,
                  VehicleType type,
                  LocalDateTime start,
                  LocalDateTime end,
                  List<Booking> existingBookings);
}
