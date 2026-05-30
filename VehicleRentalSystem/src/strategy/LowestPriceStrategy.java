package LLD_Practice.VehicleRentalSystem.src.strategy;

import LLD_Practice.VehicleRentalSystem.src.enums.VehicleType;
import LLD_Practice.VehicleRentalSystem.src.model.Booking;
import LLD_Practice.VehicleRentalSystem.src.model.Branch;

import java.time.LocalDateTime;
import java.util.List;

public class LowestPriceStrategy implements VehicleSelectionStrategy {

    @Override
    public Branch select(List<Branch> branches,
                         VehicleType type,
                         LocalDateTime start,
                         LocalDateTime end,
                         List<Booking> existingBookings) {

        Branch bestBranch = null;
        int bestPrice = Integer.MAX_VALUE;

        // loop all branches and find cheapest one with available vehicle
        for (int i = 0; i < branches.size(); i++) {
            Branch branch = branches.get(i);

            // skip if branch doesn't have this vehicle type
            if (!branch.getInventory().containsKey(type)) {
                continue;
            }

            int totalCount = branch.getInventory().get(type);

            // count how many of this type at this branch are booked in the given slot
            int bookedCount = 0;
            for (Booking b : existingBookings) {
                if (!b.getBranchName().equals(branch.getName())) {
                    continue;
                }
                if (b.getType() != type) {
                    continue;
                }

                // overlap check: existing.start < newEnd && newStart < existing.end
                if (b.getStart().isBefore(end) && start.isBefore(b.getEnd())) {
                    bookedCount++;
                }
            }

            int available = totalCount - bookedCount;
            if (available <= 0) {
                continue;
            }

            int price = branch.getPriceMap().get(type);
            if (price < bestPrice) {
                bestPrice = price;
                bestBranch = branch;
            }
        }

        return bestBranch;
    }
}
